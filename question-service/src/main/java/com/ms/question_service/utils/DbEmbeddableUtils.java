package com.ms.question_service.utils;

import jakarta.persistence.Embeddable;
import lombok.*;

@Getter
@Setter
public class DbEmbeddableUtils {
        private String one;
        private String two;
        private String three;
        private String four;

    @Override
    public String toString() {
        return String.format("""
                {
                "one":"%s",
                "two":"%s",
                "three":"%s",
                "four":"%s"
                }
                """,one,two,three,four);
    }
}
