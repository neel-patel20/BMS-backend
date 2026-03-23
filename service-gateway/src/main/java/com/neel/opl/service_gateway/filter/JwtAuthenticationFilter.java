package com.neel.opl.service_gateway.filter;


import com.neel.opl.service_gateway.util.JwtValidateUtil;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@Component
public class JwtAuthenticationFilter implements GlobalFilter, Ordered {

    @Autowired
    private JwtValidateUtil jwtUtil;

    private static final List<String> PUBLIC_ENDPOINTS = List.of(
            "/auth/login",
            "/auth/signup"
    );

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {

        String path = exchange.getRequest().getURI().getPath();

        System.out.println("Path :" + path);

        // ✅ 1. Skip public endpoints
        if (PUBLIC_ENDPOINTS.stream().anyMatch(path::startsWith)) {
            return chain.filter(exchange);
        }

        // ✅ 2. Get Authorization header
        String authHeader = exchange.getRequest()
                .getHeaders()
                .getFirst(HttpHeaders.AUTHORIZATION);

        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            System.out.println("Bearer token check");
            return onError(exchange,  HttpStatus.UNAUTHORIZED);
        }

        String token = authHeader.substring(7);

        // ✅ 3. Validate token
        if (!jwtUtil.isTokenValid(token)) {
            System.out.println("check validate token");
            System.out.println("Token: "+token);
            return onError(exchange,  HttpStatus.UNAUTHORIZED);
        }

        // ✅ 4. Extract claims
        Claims claims = jwtUtil.extractClaims(token);

        System.out.println("Claims "+ claims);
        String username = claims.getSubject();
        List<String> roles = claims.get("role", List.class);
//
//        if (roles == null || roles.isEmpty()) {
//            return onError(exchange, HttpStatus.FORBIDDEN);
//        }
//
//        // ✅ 5. Role-based authorization
//        if (path.startsWith("/admin") && !roles.contains("ADMIN")) {
//            return onError(exchange, HttpStatus.FORBIDDEN);
//        }
//
//        if (path.startsWith("/auth-admin") && !roles.contains("ADMIN")) {
//            return onError(exchange, HttpStatus.FORBIDDEN);
//        }
//
//        if (path.startsWith("/user") && !roles.contains("USER")) {
//            return onError(exchange,  HttpStatus.FORBIDDEN);
//        }
//        System.out.println("checking hospital");
//
//        if (path.startsWith("/hospital") && !roles.contains("HOSPITAL")) {
//            return onError(exchange, HttpStatus.FORBIDDEN);
//        }



        // ✅ 6. Add headers for downstream services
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
