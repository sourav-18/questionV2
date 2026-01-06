package com.ms.question_service.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.ms.question_service.utils.DbEmbeddableUtils;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnTransformer;
import org.hibernate.annotations.Type;

import java.util.Map;

@Entity(name = "questions")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuestionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id ;

    private String question;

    @Column(columnDefinition = "json")
    @ColumnTransformer(write = "?::json")
    private String options;
    private String answer;
    private Integer topicId;

    @Column(columnDefinition = "VARCHAR(255) DEFAULT 'ACTIVE'")
    private String status;

    @Column(columnDefinition = "BOOL DEFAULT FALSE")
    private Boolean isPublish;

}
