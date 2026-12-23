package tz.tekora.api.observability;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.boot.actuate.endpoint.annotation.Endpoint;
import org.springframework.boot.actuate.endpoint.annotation.ReadOperation;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

/**
 * Observability metrics for Phase 10 security hardening.
 * Tracks API request counts by endpoint and status code.
 * In production, these metrics should be exported to Prometheus or similar.
 */
@Component
@Endpoint(id = "tekora-metrics")
public class TekoraMetricsEndpoint {

    private final MeterRegistry meterRegistry;
    private final ConcurrentHashMap<String, Counter> requestCounters = new ConcurrentHashMap<>();

    public TekoraMetricsEndpoint(MeterRegistry meterRegistry) {
        this.meterRegistry = meterRegistry;
    }

    /**
     * Record an API request for metrics tracking.
     */
    public void recordRequest(String endpoint, String status) {
        String key = endpoint + ":" + status;
        requestCounters.computeIfAbsent(key, k ->
                meterRegistry.counter("tekora.api.requests", "endpoint", k));
    }

    /**
     * Get current metrics snapshot.
     */
    @ReadOperation
    public MetricsSnapshot metrics() {
        return new MetricsSnapshot(requestCounters);
    }

    public record MetricsSnapshot(ConcurrentHashMap<String, Counter> counters) {}
}
