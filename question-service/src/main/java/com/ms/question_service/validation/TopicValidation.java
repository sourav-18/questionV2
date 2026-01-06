package com.ms.question_service.validation;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

public class TopicValidation {
    @Setter
    @Getter
   public static class  CreateBody{

       @NotBlank(message = "details can not be empty" )
       @Size(min = 50, max = 5000, message = "Details must be between {min} and {max} characters")
       private String details;

       @NotBlank(message = "subject can not be empty")
       private String subject;
   }

    @Setter
    @Getter
    public static class UpdateBody{

        @Min(value = 1, message = "id is required or id should grater then 0")
        private int id ;

        @NotBlank(message = "details can not be empty" )
        @Size(min = 50, max = 5000, message = "Details must be between {min} and {max} characters")
        private String details;

        @NotBlank(message = "subject can not be empty")
        private String subject;
    }
}
