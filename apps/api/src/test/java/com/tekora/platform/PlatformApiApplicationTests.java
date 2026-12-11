package com.tekora.platform;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.test.context.ActiveProfiles;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class PlatformApiApplicationTests {
    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate client;

    @Test
    void healthIsAvailableAndUnknownRoutesAreDenied() {
        assertThat(client.getForEntity("http://localhost:" + port + "/actuator/health", String.class).getStatusCode())
            .isEqualTo(HttpStatus.OK);
        assertThat(client.getForEntity("http://localhost:" + port + "/api/v1/not-yet-implemented", String.class).getStatusCode())
            .isEqualTo(HttpStatus.FORBIDDEN);
    }
}
