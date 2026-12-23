package tz.tekora.api.observability;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Metrics filter that records API request counts by endpoint and status code.
 * Used for Phase 10 observability and performance monitoring.
 */
public class MetricsFilter extends OncePerRequestFilter {

    private final TekoraMetricsEndpoint metricsEndpoint;

    public MetricsFilter(TekoraMetricsEndpoint metricsEndpoint) {
        this.metricsEndpoint = metricsEndpoint;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String endpoint = request.getRequestURI();
        filterChain.doFilter(request, response);
        String status = String.valueOf(response.getStatus());
        metricsEndpoint.recordRequest(endpoint, status);
    }
}
