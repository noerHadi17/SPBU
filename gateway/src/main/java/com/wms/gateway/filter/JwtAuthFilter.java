package com.wms.gateway.filter;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.UUID;

@Component
public class JwtAuthFilter implements GlobalFilter, Ordered {
    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        HttpHeaders headers = exchange.getRequest().getHeaders();
        String corr = headers.getFirst("X-Correlation-Id");
        if (corr == null || corr.isBlank()) {
            exchange = exchange.mutate().request(r -> r.headers(h -> h.add("X-Correlation-Id", UUID.randomUUID().toString()))).build();
        }

        String auth = headers.getFirst(HttpHeaders.AUTHORIZATION);
        if (auth != null && auth.startsWith("Bearer ")) {
            try {
                String[] parts = auth.substring(7).split("\\.");
                if (parts.length >= 2) {
                    String payload = new String(Base64.getUrlDecoder().decode(parts[1]), StandardCharsets.UTF_8);
                    JsonNode node = objectMapper.readTree(payload);
                    if (node.has("sub")) {
                        String sub = node.get("sub").asText();
                        exchange = exchange.mutate().request(r -> r.headers(h -> h.add("X-User-Id", sub))).build();
                    }
                }
            } catch (Exception ignored) {
                // TODO: verify signature using real secret
            }
        }
        return chain.filter(exchange);
    }

    @Override
    public int getOrder() { return -1; }
}
