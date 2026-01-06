package com.ms.auth_service.repository;

import com.ms.auth_service.entity.TeacherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepo extends JpaRepository<TeacherEntity,Integer> {
    public TeacherEntity findByMobileAndPassword(String mobile,String password);
    public TeacherEntity findOneByMobile(String mobile);
}
