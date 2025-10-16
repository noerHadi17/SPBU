package com.wms.gateway.filter;

import org.junit.jupiter.api.Test;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.*;

class JwtAuthFilterTest {
    @Test
    void addsCorrelationIdWhenMissing() {
        JwtAuthFilter filter = new JwtAuthFilter();
        MockServerWebExchange exchange = MockServerWebExchange.from(MockServerHttpRequest.get("/test").build());
        GatewayFilterChain chain = ex -> {
            assertTrue(ex.getRequest().getHeaders().containsKey("X-Correlation-Id"));
            return Mono.empty();
        };
        filter.filter(exchange, chain).block();
    }
}

