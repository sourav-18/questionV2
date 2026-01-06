package com.ms.auth_service.services;

import com.ms.auth_service.dto.*;
import com.ms.auth_service.entity.StudentEntity;
import com.ms.auth_service.entity.TeacherEntity;
import com.ms.auth_service.repository.StudentRepo;
import com.ms.auth_service.repository.TeacherRepo;
import com.ms.auth_service.utils.ResponseUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final StudentRepo studentRepo;
    private final TeacherRepo teacherRepo;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final JwtService jwtService;

    public Map<String, Object> StudentRegister(StudentRegisterDto studentRegisterDto) throws IllegalAccessException {
        String mobile = studentRegisterDto.getMobile();
        String name = studentRegisterDto.getName();
        StudentEntity isStudentAlReadyExist = studentRepo.findOneByMobile(mobile);
        if (isStudentAlReadyExist != null) throw new IllegalAccessException("Student already exist");

        String encodedPassword = bCryptPasswordEncoder.encode(studentRegisterDto.getPassword());
        StudentEntity student = StudentEntity.builder().name(name).mobile(mobile).password(encodedPassword)
                .build();
        studentRepo.save(student);
        return ResponseUtils.sendSuccess("Student Register successfully", null);
    }

    public Map<String, Object> teacherRegister(TeacherRegisterDto teacherRegisterDto) throws IllegalAccessException {
        String mobile = teacherRegisterDto.getMobile();
        String name = teacherRegisterDto.getName();
        TeacherEntity isTeacherAlReadyExist = teacherRepo.findOneByMobile(mobile);
        if (isTeacherAlReadyExist != null) throw new IllegalAccessException("Teacher already exist");

        String encodedPassword = bCryptPasswordEncoder.encode(teacherRegisterDto.getPassword());
        TeacherEntity teacher = TeacherEntity.builder().name(name).mobile(mobile).password(encodedPassword)
                .build();
        teacherRepo.save(teacher);
        return ResponseUtils.sendSuccess("Teacher Register successfully", null);
    }

    public Map<String, Object> StudentLogin(StudentLoginDto studentLoginDto) throws IllegalAccessException {
        StudentEntity student = studentRepo.findOneByMobile(studentLoginDto.getMobile());
        if (student == null) throw new IllegalAccessException("Invalid Student or Password");
        if (!isValidPassword(studentLoginDto.getPassword(), student.getPassword()))
            throw new IllegalAccessException("Invalid Student or Password");
        JwtTokenDataDto jwtTokenDataDto = JwtTokenDataDto.builder().id(student.getId()).name(student.getName()).role("ROLE_STUDENT").build();
        String token = jwtService.generateToken(String.valueOf(student.getId()), jwtTokenDataDto);
        return ResponseUtils.sendSuccess("Student Login successfully", token);
    }

    public Map<String, Object> teacherLogin(TeacherLoginDto teacherLoginDto) throws IllegalAccessException {
        TeacherEntity teacher = teacherRepo.findOneByMobile(teacherLoginDto.getMobile());
        if (teacher == null) throw new IllegalAccessException("Invalid teacher or Password");
        if (!isValidPassword(teacherLoginDto.getPassword(), teacher.getPassword()))
            throw new IllegalAccessException("Invalid teacher or password");
        JwtTokenDataDto jwtTokenDataDto = JwtTokenDataDto.builder().id(teacher.getId()).name(teacher.getName()).role("ROLE_TEACHER").build();
        String token = jwtService.generateToken(String.valueOf(teacher.getId()), jwtTokenDataDto);
        return ResponseUtils.sendSuccess("Teacher login successfully", token);
    }

    public boolean isValidPassword(String rawPassword, String encodedPassword) {
        return bCryptPasswordEncoder.matches(rawPassword, encodedPassword);
    }

}
