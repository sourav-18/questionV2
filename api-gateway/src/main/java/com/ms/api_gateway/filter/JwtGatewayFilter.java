package com.ms.api_gateway.filter;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.api_gateway.dto.JwtTokenDataDto;
import com.ms.api_gateway.services.JwtService;
import io.jsonwebtoken.Claims;
import lombok.RequiredArgsConstructor;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.core.Ordered;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.util.List;

@RequiredArgsConstructor
public class JwtGatewayFilter implements GatewayFilter, Ordered {

    private final JwtService jwtService;
    private final List<String> roles;
    @Override

    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {


        String authorizationHeader = exchange.getRequest().getHeaders().getFirst("Authorization");
        if (authorizationHeader == null) {
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }
        String jwtToken = authorizationHeader.split("Bearer ")[1];
        Claims jwtClaims=jwtService.extractAllclaims(jwtToken);

        if(jwtClaims==null){
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        ObjectMapper mapper = new ObjectMapper();
        JwtTokenDataDto jwtTokenDataDto = mapper.convertValue(jwtClaims.get("data"),JwtTokenDataDto.class);

        if(!roles.isEmpty()&&!roles.contains(jwtTokenDataDto.getRole())){
            System.out.println("Role invalid "+jwtTokenDataDto.getRole());
            exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
            return exchange.getResponse().setComplete();
        }

        String userId= jwtClaims.getSubject();

        ServerHttpRequest mutatedRequest = exchange.getRequest()
                .mutate()
                .header("X-User-Id", userId)
                .build();

        return chain.filter(exchange.mutate().request(mutatedRequest).build());
    }

    @Override
    public int getOrder() {
        return 2;
    }
}
