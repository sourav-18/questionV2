package com.ms.question_service.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.ms.question_service.utils.DbEmbeddableUtils;
import lombok.*;

import java.util.Map;

@Getter
@Setter
@JsonInclude(JsonInclude.Include.NON_NULL)
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class QuestionDto {
    private int id;
    public String question;
    public DbEmbeddableUtils options;
    private String answer;
}
