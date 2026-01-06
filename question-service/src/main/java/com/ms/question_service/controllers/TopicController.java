package com.ms.question_service.controllers;

import com.ms.question_service.services.QuestionService;
import com.ms.question_service.services.TopicService;
import com.ms.question_service.utils.ResponseUtils;
import com.ms.question_service.validation.TopicValidation;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/topics")
public class TopicController {

//    @PostMapping
//    public QuestionDto create(@RequestBody TopicDto newTopic) throws JsonProcessingException {
////        GeminiAi.getAiRes(newTopic.getDetails());
////        System.out.println(newTopic.getDetails());
//        String jsonData = """
//                                ```json
//                                [
//                                {
//                                        "question": "Which of the following is a primary function of algebra?",
//                                "options": {
//                            "one": "To visualize geometric shapes",
//                                    "two": "To solve mathematical equations and derive unknown quantities",
//                                    "three": "To interpret historical data",
//                                    "four": "To compose musical melodies"
//                        },
//                        "answer": "two"
//                  },
//                        {
//                            "question": "What do variables in algebra represent?",
//                                "options": {
//                            "one": "Known numerical values",
//                                    "two": "Symbols representing unknown quantities",
//                                    "three": "Geometric constants",
//                                    "four": "Mathematical operations"
//                        },
//                            "answer": "two"
//                        }
//                ]
//                ```
//                """;
//
//        String filterJson = jsonData.replace("```json", "").replace("```", "");
//        ObjectMapper objectMapper = new ObjectMapper();
//        TypeFactory typeFactory = objectMapper.getTypeFactory();
//        List<QuestionDto> someClassList = objectMapper.readValue(filterJson, typeFactory.constructCollectionType(List.class, QuestionDto.class));
//        return someClassList.get(0);
    /// /        return "";
//
//    }
    private final TopicService topicService;
    private final QuestionService questionService;

    public TopicController(TopicService topicService, QuestionService questionService) {
        this.topicService = topicService;
        this.questionService = questionService;
    }

    @PostMapping
    public Map<String, Object> create(HttpServletRequest request,@Validated @RequestBody TopicValidation.CreateBody newTopic) {
        int userId= Integer.parseInt(request.getHeader("X-User-Id"));
        int topicId=topicService.create(newTopic,userId);
        return ResponseUtils.sendSuccess("Topic create successfully", topicId);
    }

    @PutMapping
    public Map<String, Object> update(HttpServletRequest request,@Validated @RequestBody TopicValidation.UpdateBody updateTopicData) throws IllegalAccessException {
        int userId= Integer.parseInt(request.getHeader("X-User-Id"));
        topicService.update(updateTopicData,userId);
        return ResponseUtils.sendSuccess("Topic update successfully", null);
    }

    @PatchMapping("/{id}")
    public Map<String, Object> delete(HttpServletRequest request,@PathVariable("id") int id) throws IllegalAccessException {
        int userId= Integer.parseInt(request.getHeader("X-User-Id"));
        topicService.delete(id,userId);
        return ResponseUtils.sendSuccess("Topic delete successfully", null);
    }

    @GetMapping("/my")
    public Map<String, Object> myTopic(HttpServletRequest request, @RequestParam Map<String,String> allParams) throws IllegalAccessException {
        int userId= Integer.parseInt(request.getHeader("X-User-Id"));
        return ResponseUtils.sendSuccess("Topic List fetch successfully", topicService.myTopic(allParams,userId));
    }

    @PatchMapping("/publish/{id}")
    public Map<String, Object> publish(HttpServletRequest request,@PathVariable("id") int id) throws IllegalAccessException {
        int userId= Integer.parseInt(request.getHeader("X-User-Id"));
        return questionService.publishQuestion(id,userId);
    }

}
