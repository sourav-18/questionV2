package com.ms.question_service.utils;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.ms.question_service.dto.QuestionDto;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public class JsonUtils {

    public static  <T> List<T> parseJsonArray (String JsonData, Class<T> clazz) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        TypeFactory typeFactory = objectMapper.getTypeFactory();
        List<T> listData = objectMapper.readValue(JsonData, typeFactory.constructCollectionType(List.class, clazz));
        return listData;
    }

    public static String objectToJsonString(Object obj) throws JsonProcessingException {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(obj);
    }

//    public static <T> T jsonStringToObject(String jsonString, Class<T> clazz) throws JsonProcessingException {
//            ObjectMapper objectMapper = new ObjectMapper();
//            return objectMapper.readValue(jsonString, clazz);
//    }

    public static Map<String, String> jsonStringToMap(String jsonString) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.readValue(jsonString, new TypeReference<Map<String, String>>() {});
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

}
