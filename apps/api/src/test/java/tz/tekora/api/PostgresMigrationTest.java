package tz.tekora.api;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.condition.EnabledIfEnvironmentVariable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.test.context.ActiveProfiles;

/**
 * Executes the Flyway migration against a real PostgreSQL instance.
 *
 * <p>Skipped locally unless TEKORA_TEST_DB_URL is set. CI provides it through
 * the PostgreSQL service container, so the migration is verified there rather
 * than claimed from H2.
 */
@SpringBootTest
@ActiveProfiles("postgres-it")
@EnabledIfEnvironmentVariable(named = "TEKORA_TEST_DB_URL", matches = ".+")
class PostgresMigrationTest {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    void migrationCreatesFoundationTables() {
        Integer applied = jdbcTemplate.queryForObject(
                "SELECT count(*) FROM flyway_schema_history WHERE success = true", Integer.class);
        assertTrue(applied != null && applied > 0, "Flyway history should contain an applied migration");

        Integer tables = jdbcTemplate.queryForObject(
                "SELECT count(*) FROM information_schema.tables "
                        + "WHERE table_schema = 'public' "
                        + "AND table_name IN ('organization', 'organization_membership')",
                Integer.class);
        assertEquals(2, tables);
    }
}
