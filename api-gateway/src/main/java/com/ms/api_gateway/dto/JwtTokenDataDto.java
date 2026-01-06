package com.ms.api_gateway.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class JwtTokenDataDto {
    int id;
    String name;
    String role;
}
