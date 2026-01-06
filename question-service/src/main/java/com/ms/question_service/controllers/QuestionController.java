package com.ms.question_service.controllers;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.ms.question_service.dto.QuestionDto;
import com.ms.question_service.dto.TopicDto;
import com.ms.question_service.services.QuestionService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.ms.question_service.validation.TopicValidation;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/generate/{topicId}")
    public Map<String, Object> generate(@PathVariable("topicId") int topicId) {
        return questionService.generate(topicId);
    }

//    @PreAuthorize("hasRole('TEACHER')")
    @GetMapping("/topic/{topicId}")
    public Map<String, Object> listByTopicId(@PathVariable("topicId") int topicId,@RequestParam Map<String,String> allParams) throws IllegalAccessException {
        return questionService.listByTopicId(topicId,allParams);
    }

    @GetMapping("/{id}")
    public Map<String, Object> detailsId(@PathVariable("id") int id,@RequestParam Map<String,String> allParams) {
        return questionService.details(id);
    }

    @PutMapping("/{id}")
    public Map<String, Object> detailsId(HttpServletRequest request, @RequestBody QuestionDto questionDto) throws JsonProcessingException, IllegalAccessException {
        int userId= Integer.parseInt(request.getHeader("X-User-Id"));
        return questionService.update(questionDto,userId);
    }



}
