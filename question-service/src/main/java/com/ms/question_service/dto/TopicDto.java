package com.ms.question_service.dto;


import com.ms.question_service.validation.TopicValidation;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;


@ToString
@Getter
@Setter
@AllArgsConstructor
public class TopicDto {
    private int id ;
    private String subject;
    private String details;
    private LocalDateTime createdAt;
}
