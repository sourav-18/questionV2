package com.ms.question_service.utils;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ListUtils<T> {
    List<T> content;
    Long totalCount;
}
