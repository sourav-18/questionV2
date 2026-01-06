package com.ms.question_service.entity;

import com.ms.question_service.entity.type.TopicStatus;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Entity(name = "topics")
@Getter
@Setter
public class TopicEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id ;

    @Column(nullable = false,columnDefinition = "TEXT")
    private String details;

    @Column(nullable = false)
    private String subject;

    @Column(nullable = false,name = "created_by")
    private int cratedBy;

    @Enumerated(EnumType.STRING)
    private TopicStatus status=TopicStatus.ACTIVE;

    @CreationTimestamp
    @Column(updatable = false,name = "created_at")
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

//    @PrePersist
//    protected void onCreate() {
//        crated_at = LocalDateTime.now();
//        updated_at = LocalDateTime.now();
//    }
//
//    @PreUpdate
//    protected void onUpdate() {
//        updated_at = LocalDateTime.now();
//    }
}
