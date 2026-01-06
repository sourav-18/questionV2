package com.ms.auth_service.dto;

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
