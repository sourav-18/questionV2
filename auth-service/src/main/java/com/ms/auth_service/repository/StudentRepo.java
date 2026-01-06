package com.ms.auth_service.repository;

import com.ms.auth_service.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepo extends JpaRepository<StudentEntity,Integer> {
    public StudentEntity findOneByMobile(String mobile);
    public StudentEntity findByMobileAndPassword(String mobile,String password);
}
