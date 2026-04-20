package com.neel.opl.service_gateway.filter;

import com.neel.opl.service_gateway.util.JwtUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Autowired
    private JwtUtil jwtUtil;

    private static final List<String> PUBLIC_ENDPOINTS = List.of(
            "/auth/login",
            "/auth/signup",
            "/auth/forgot-password",
            "/auth/reset-password",
            "/hospital/add",
            "/donor/add"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        // Pass OPTIONS preflight requests through immediately.
        // CorsWebFilter handles them — JWT validation must not run on preflight.
        if (HttpMethod.OPTIONS.equals(exchange.getRequest().getMethod())) {
            return chain.filter(exchange);
        }

        String path = exchange.getRequest().getURI().getPath();

        if (PUBLIC_ENDPOINTS.stream().anyMatch(path::startsWith)) {
            return chain.filter(exchange);
        }

        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        String token = authHeader.substring(7);

        if (!jwtUtil.isTokenValid(token)) {
            return onError(exchange, HttpStatus.UNAUTHORIZED);
        }

        Claims claims = jwtUtil.extractClaims(token);
        String username = claims.getSubject();
        List<String> roles = claims.get("role", List.class);

        if (roles == null || roles.isEmpty()) {
            return onError(exchange, HttpStatus.FORBIDDEN);
        }

        if (path.startsWith("/admin") && !roles.contains("ADMIN")) {
            return onError(exchange, HttpStatus.FORBIDDEN);
        }

        if (path.startsWith("/auth-admin") && !roles.contains("ADMIN")) {
            return onError(exchange, HttpStatus.FORBIDDEN);
        }

        if (path.startsWith("/donor") && !(roles.contains("DONOR") || roles.contains("ADMIN"))) {
            return onError(exchange, HttpStatus.FORBIDDEN);
        }

        if (path.startsWith("/hospital") && !(roles.contains("HOSPITAL") || roles.contains("ADMIN"))) {
            return onError(exchange, HttpStatus.FORBIDDEN);
        }

        var mutatedRequest = exchange.getRequest().mutate()
                .header("X-User-Name", username)
                .header("X-User-Roles", String.join(",", roles))
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    private Mono<Void> onError(ServerWebExchange exchange, HttpStatus status) {
        ServerHttpResponse response = exchange.getResponse();
        response.setStatusCode(status);
        return response.setComplete();
    }

    @Override
    public int getOrder() {
        return -1;
    }
}
