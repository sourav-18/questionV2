package com.ms.auth_service.dto;


import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class TeacherLoginDto {
    @NotNull(message = "mobile can not be null")
    private String mobile;

    @NotNull(message = "password can not be null")
    private String password;
}
