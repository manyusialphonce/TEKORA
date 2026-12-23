package tz.tekora.api.security;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.Instant;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Rate limiting filter for Phase 10 security hardening.
 * Provides simple per-IP rate limiting to protect against abuse.
 * In production, this should be backed by Redis for distributed rate limiting.
 */
@Component
public class RateLimitingFilter extends OncePerRequestFilter {

    private static final int MAX_REQUESTS_PER_MINUTE = 100;
    private final ConcurrentHashMap<String, RateLimitEntry> clients = new ConcurrentHashMap<>();

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        String clientIp = request.getRemoteAddr();
        RateLimitEntry entry = clients.computeIfAbsent(clientIp, k -> new RateLimitEntry());

        synchronized (entry) {
            Instant now = Instant.now();
            if (entry.windowStart == null || now.isAfter(entry.windowStart.plusSeconds(60))) {
                entry.windowStart = now;
                entry.count = 0;
            }
            entry.count++;

            if (entry.count > MAX_REQUESTS_PER_MINUTE) {
                response.setStatus(429);
                response.setHeader("Retry-After", "60");
                response.getWriter().write("{\"error\":\"rate_limit_exceeded\"}");
                return;
            }
        }

        filterChain.doFilter(request, response);
    }

    static class RateLimitEntry {
        Instant windowStart;
        int count;
    }
}
