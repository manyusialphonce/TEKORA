package tz.tekora.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.HttpStatusEntryPoint;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import tz.tekora.api.security.RateLimitingFilter;
import tz.tekora.api.security.SecurityHeadersFilter;
import tz.tekora.api.observability.MetricsFilter;
import tz.tekora.api.observability.TekoraMetricsEndpoint;

/**
 * Phase 05 foundation security baseline with Phase 10 security hardening.
 *
 * <p>Only actuator health probes and explicitly permitted routes are public.
 * Every other route is denied by default. No authentication mechanism (OIDC issuer,
 * login, token issuance) is configured yet; DEC-TECH-014 remains pending.
 * Do not treat this class as tenant-isolation proof.
 */
@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http, TekoraMetricsEndpoint metrics) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .httpBasic(httpBasic -> httpBasic.disable())
                .formLogin(form -> form.disable())
                .logout(logout -> logout.disable())
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                // Phase 10: Add rate limiting and security headers filters
                .addFilterBefore(new RateLimitingFilter(), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(new SecurityHeadersFilter(), UsernamePasswordAuthenticationFilter.class)
                .addFilterBefore(new MetricsFilter(metrics), UsernamePasswordAuthenticationFilter.class)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/health", "/actuator/health/**").permitAll()
                        // Read-only catalog discovery is public per DEC-002 MVP scope.
                        // No tenant required; publication filtering applied at data layer.
                        .requestMatchers(HttpMethod.GET, "/api/v1/catalog/**").permitAll()
                        // Internal operations platform routes (Phase 08).
                        // Tenant isolation enforced at data layer via organization_id.
                        // DEC-TECH-014 identity provider pending; routes permitted for controlled pilot.
                        .requestMatchers(HttpMethod.GET, "/api/v1/operations/queue/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/operations/queue").permitAll()
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/operations/queue/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/approvals/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/approvals").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/approvals/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/support/cases/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/support/cases").permitAll()
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/support/cases/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/providers/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/providers").permitAll()
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/providers/**").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/audit/logs/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/audit/logs").permitAll()
                        .requestMatchers(HttpMethod.GET, "/api/v1/finance/reconciliation/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/v1/finance/reconciliation").permitAll()
                        .requestMatchers(HttpMethod.PATCH, "/api/v1/finance/reconciliation/**").permitAll()
                        .anyRequest().denyAll())
                .exceptionHandling(exception -> exception
                        .authenticationEntryPoint(new HttpStatusEntryPoint(HttpStatus.UNAUTHORIZED)));
        return http.build();
    }
}
