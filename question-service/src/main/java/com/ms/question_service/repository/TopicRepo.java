package com.ms.question_service.repository;


import com.ms.question_service.dto.TopicDto;
import com.ms.question_service.entity.TopicEntity;
import com.ms.question_service.entity.type.TopicStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TopicRepo extends JpaRepository<TopicEntity,Integer> {

    @Modifying
    @Query("UPDATE topics SET subject=:subject,details=:details WHERE id=:id")
    public int updateById(@Param("id") int id, @Param("subject") String subject, @Param("details") String details);

    @Modifying
    @Query(value = "UPDATE topics SET status=:status WHERE id=:id",nativeQuery = true)
    public int updateStatusById(@Param("id") int id, @Param("status") String status);

    @Query("SELECT id,subject,details,createdAt FROM topics WHERE status=:status AND cratedBy=:cratedBy")
    public Page<TopicDto> findByStatusAndCratedBy(@Param("status") TopicStatus status, @Param("cratedBy") int cratedBy, Pageable pageable);

    @Query("SELECT id FROM topics WHERE id=:id AND cratedBy=:cratedBy")
    public Integer findByIdAndCratedBy(@Param("id")int id,@Param("cratedBy")int cratedBy);

}
