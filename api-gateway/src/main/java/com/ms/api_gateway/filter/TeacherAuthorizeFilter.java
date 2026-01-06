package com.ms.api_gateway.filter;

import com.ms.api_gateway.services.JwtService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class TeacherAuthorizeFilter extends AbstractGatewayFilterFactory<TeacherAuthorizeFilter.Config> {

    private final JwtService jwtService;

    public TeacherAuthorizeFilter(JwtService jwtService) {
        super(TeacherAuthorizeFilter.Config.class);
        this.jwtService = jwtService;
    }

    @Override
    public GatewayFilter apply(TeacherAuthorizeFilter.Config config) {
        return new JwtGatewayFilter(jwtService, List.of("ROLE_TEACHER"));
    }

    @Getter
    @Setter
    public static class Config{
        private boolean enabled;
    }
}