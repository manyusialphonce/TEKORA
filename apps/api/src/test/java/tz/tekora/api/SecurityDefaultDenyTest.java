package tz.tekora.api;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.core.env.Environment;
import org.springframework.test.context.ActiveProfiles;

/**
 * Verifies the Phase 05 security baseline: health probes are public and every
 * other route is denied. Uses the JDK HTTP client against a real random port.
 * This does not prove tenant isolation.
 */
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class SecurityDefaultDenyTest {

    @Autowired
    private Environment environment;

    private final HttpClient client = HttpClient.newHttpClient();

    private HttpResponse<String> get(String path) throws Exception {
        String baseUrl = "http://127.0.0.1:" + environment.getProperty("local.server.port");
        HttpRequest request = HttpRequest.newBuilder(URI.create(baseUrl + path)).GET().build();
        return client.send(request, HttpResponse.BodyHandlers.ofString());
    }

    @Test
    void healthProbeIsPublic() throws Exception {
        assertEquals(200, get("/actuator/health").statusCode());
    }

    @Test
    void apiRouteIsDenied() throws Exception {
        assertEquals(401, get("/api/v1/anything").statusCode());
    }

    @Test
    void rootRouteIsDenied() throws Exception {
        assertEquals(401, get("/").statusCode());
    }
}
