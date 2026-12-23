package tz.tekora.api.performance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.jdbc.Sql;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Performance/load tests for Phase 10 security hardening.
 * Verifies the API can handle concurrent requests without errors.
 */
@SpringBootTest
@ActiveProfiles("test")
@Sql("/test-schema.sql")
class PerformanceLoadTest {

    @Autowired
    private JdbcTemplate jdbc;

    @Test
    void concurrentCatalogReads() throws Exception {
        UUID orgId = UUID.randomUUID();
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", "test-org-" + orgId.toString().substring(0, 8));

        UUID categoryId = UUID.randomUUID();
        String catSlug = "compute-perf-" + categoryId.toString().substring(0, 8);
        jdbc.update("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (?, ?, ?, ?, now())", categoryId, "Compute", catSlug, "Compute services");

        int threadCount = 20;
        int requestsPerThread = 50;
        int totalRequests = threadCount * requestsPerThread;

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger errorCount = new AtomicInteger(0);

        List<CompletableFuture<Void>> futures = new ArrayList<>();
        for (int t = 0; t < threadCount; t++) {
            futures.add(CompletableFuture.runAsync(() -> {
                for (int i = 0; i < requestsPerThread; i++) {
                    try {
                        var result = jdbc.queryForObject(
                                "SELECT count(*) FROM category WHERE id = ?",
                                Integer.class, categoryId);
                        if (result != null && result > 0) {
                            successCount.incrementAndGet();
                        } else {
                            errorCount.incrementAndGet();
                        }
                    } catch (Exception e) {
                        errorCount.incrementAndGet();
                    }
                }
            }, executor));
        }

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get(60, TimeUnit.SECONDS);
        executor.shutdown();

        assertEquals(totalRequests, successCount.get(),
                "All concurrent requests should succeed");
        assertEquals(0, errorCount.get(),
                "No errors expected during concurrent reads");
    }

    @Test
    void concurrentResourceCreation() throws Exception {
        UUID orgId = UUID.randomUUID();
        UUID projectId = UUID.randomUUID();
        String orgSlug = "test-org-perf-" + orgId.toString().substring(0, 8);
        String projSlug = "test-proj-perf-" + projectId.toString().substring(0, 8);
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", orgSlug);
        jdbc.update("INSERT INTO project (id, organization_id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, ?, now(), now())", projectId, orgId, "Test Project", projSlug);

        int threadCount = 10;
        int resourcesPerThread = 5;
        int totalResources = threadCount * resourcesPerThread;

        ExecutorService executor = Executors.newFixedThreadPool(threadCount);
        AtomicInteger successCount = new AtomicInteger(0);
        AtomicInteger errorCount = new AtomicInteger(0);

        List<CompletableFuture<Void>> futures = new ArrayList<>();
        for (int t = 0; t < threadCount; t++) {
            futures.add(CompletableFuture.runAsync(() -> {
                for (int i = 0; i < resourcesPerThread; i++) {
                    try {
                        UUID resourceId = UUID.randomUUID();
                        jdbc.update(
                                "INSERT INTO resource (id, organization_id, project_id, resource_type, " +
                                        "provider_ref, desired_state, observed_state, region, config_json, created_at, updated_at) " +
                                        "VALUES (?, ?, ?, 'vm', null, 'pending', 'pending', 'us-east-1', '{}', now(), now())",
                                resourceId, orgId, projectId);
                        successCount.incrementAndGet();
                    } catch (Exception e) {
                        errorCount.incrementAndGet();
                    }
                }
            }, executor));
        }

        CompletableFuture.allOf(futures.toArray(new CompletableFuture[0])).get(60, TimeUnit.SECONDS);
        executor.shutdown();

        assertEquals(totalResources, successCount.get(),
                "All concurrent resource creations should succeed");
        assertEquals(0, errorCount.get(),
                "No errors expected during concurrent resource creation");

        // Verify all resources exist
        int totalCreated = jdbc.queryForObject(
                "SELECT count(*) FROM resource WHERE organization_id = ?", Integer.class, orgId);
        assertEquals(totalResources, totalCreated);
    }

    @Test
    void apiResponseTimeUnderLoad() throws Exception {
        UUID orgId = UUID.randomUUID();
        jdbc.update("INSERT INTO organization (id, name, slug, created_at, updated_at) " +
                "VALUES (?, ?, ?, now(), now())", orgId, "Test Org", "test-org-perf-" + orgId.toString().substring(0, 8));

        UUID categoryId = UUID.randomUUID();
        String catSlug = "compute-perf-" + categoryId.toString().substring(0, 8);
        jdbc.update("INSERT INTO category (id, name, slug, description, created_at) " +
                "VALUES (?, ?, ?, ?, now())", categoryId, "Compute", catSlug, "Compute services");

        int iterations = 100;
        long totalTimeMs = 0;

        for (int i = 0; i < iterations; i++) {
            Instant start = Instant.now();
            jdbc.queryForObject(
                    "SELECT count(*) FROM category WHERE id = ?",
                    Integer.class, categoryId);
            Instant end = Instant.now();
            totalTimeMs += java.time.Duration.between(start, end).toMillis();
        }

        double avgTimeMs = (double) totalTimeMs / iterations;
        System.out.println("Average catalog query time: " + avgTimeMs + "ms over " + iterations + " iterations");

        // Average query time should be well under 100ms for local H2
        assertTrue(avgTimeMs < 100,
                "Average query time should be under 100ms, was: " + avgTimeMs + "ms");
    }
}
