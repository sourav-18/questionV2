package com.ms.auth_service.Controllers;

import com.ms.auth_service.dto.StudentLoginDto;
import com.ms.auth_service.dto.StudentRegisterDto;
import com.ms.auth_service.dto.TeacherLoginDto;
import com.ms.auth_service.dto.TeacherRegisterDto;
import com.ms.auth_service.services.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/students/register")
    public Map<String, Object> StudentRegister(@Validated @RequestBody StudentRegisterDto studentRegisterDto) throws IllegalAccessException {
        return authService.StudentRegister(studentRegisterDto);
    }

    @PostMapping("/students/login")
    public Map<String, Object> StudentLogin(@Validated @RequestBody StudentLoginDto studentLoginDto) throws IllegalAccessException {
        return authService.StudentLogin(studentLoginDto);
    }

    @PostMapping("/teachers/register")
    public Map<String, Object> teacherRegister(@Validated @RequestBody TeacherRegisterDto teacherRegisterDto) throws IllegalAccessException {
        return authService.teacherRegister(teacherRegisterDto);
    }

    @PostMapping("/teachers/login")
    public Map<String, Object> teacherLogin(@Validated @RequestBody TeacherLoginDto teacherLoginDto) throws IllegalAccessException {
        return authService.teacherLogin(teacherLoginDto);
    }
}
