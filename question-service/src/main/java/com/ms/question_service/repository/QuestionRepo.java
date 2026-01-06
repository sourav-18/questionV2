package com.ms.question_service.repository;

import com.ms.question_service.entity.QuestionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface QuestionRepo extends JpaRepository<QuestionEntity,Integer> {
    public Page<QuestionEntity> findByTopicIdAndStatus(int topicId, String status, Pageable pageable);

    @Modifying
    @Query(value = "UPDATE questions SET isPublish=true WHERE topicId=:topicId")
    public int publishQuestion (@Param("topicId") int topicId);
}
