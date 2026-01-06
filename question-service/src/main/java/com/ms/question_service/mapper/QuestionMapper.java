package com.ms.question_service.mapper;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.question_service.dto.QuestionDto;
import com.ms.question_service.entity.QuestionEntity;
import com.ms.question_service.utils.DbEmbeddableUtils;

public class QuestionMapper {

    public static QuestionDto toDto(QuestionEntity questionEntity) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            return QuestionDto.builder()
                    .id(questionEntity.getId())
                    .question(questionEntity.getQuestion())
                    .options(objectMapper.readValue(questionEntity.getOptions(), DbEmbeddableUtils.class))
                    .answer(questionEntity.getAnswer())
                    .build();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
