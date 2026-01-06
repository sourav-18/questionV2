package com.ms.question_service.services;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.ms.question_service.Ai.GeminiAi;
import com.ms.question_service.dto.QuestionDto;
import com.ms.question_service.entity.QuestionEntity;
import com.ms.question_service.entity.TopicEntity;
import com.ms.question_service.mapper.QuestionMapper;
import com.ms.question_service.repository.QuestionRepo;
import com.ms.question_service.repository.TopicRepo;
import com.ms.question_service.utils.DbEmbeddableUtils;
import com.ms.question_service.utils.JsonUtils;
import com.ms.question_service.utils.ListUtils;
import com.ms.question_service.utils.ResponseUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final TopicRepo topicRepo;
    private final QuestionRepo questionRepo;

    public Map<String, Object> generate(int topicId) {
        TopicEntity topic = topicRepo.findById(topicId).orElse(null);
        if (topic == null) throw new IllegalArgumentException("Topic not found");
        String aiRes = GeminiAi.getQuestionByTopic(topic.getDetails());//todo filter question (is question formate valid or not)
        if (aiRes == null) throw new IllegalArgumentException("something wrong in ai");
        aiRes = aiRes.substring(7, aiRes.length() - 3);
        List<QuestionDto> questions = null;
        try {
            questions = JsonUtils.parseJsonArray(aiRes, QuestionDto.class);
        } catch (Exception err) {
            System.out.println(err);
            return ResponseUtils.sendError("Failed to parse json", null);
        }
        List<QuestionEntity> questionList = new ArrayList<>();
        questions.forEach((item) -> {
            try {
                QuestionEntity question = QuestionEntity.builder().question(item.getQuestion())
                        .options(JsonUtils.objectToJsonString(item.getOptions()))
                        .answer(item.getAnswer())
                        .topicId(topicId)
                        .status("ACTIVE")
                        .build();
                questionList.add(question);
            } catch (JsonProcessingException e) {
                throw new RuntimeException(e);
            }
        });
        questionRepo.saveAll(questionList);

        return ResponseUtils.sendSuccess("Question generate successfully", null);
    }

    public Map<String, Object> listByTopicId(int topicId,Map<String,String> allParams) throws IllegalAccessException {
        ObjectMapper objectMapper=new ObjectMapper();
        int page=allParams.get("page")==null?1:Integer.parseInt(allParams.get("page"));
        int limit=allParams.get("limit")==null?10:Integer.parseInt(allParams.get("limit"));
        String sortBy=allParams.get("sortBy")==null?"desc":allParams.get("sortBy");

        Pageable pageable= PageRequest.of(page-1,limit, Sort.by(Sort.Direction.DESC,"id"));
        Page<QuestionEntity> questionEntityList =questionRepo.findByTopicIdAndStatus(topicId,"ACTIVE",pageable);

        if(questionEntityList.isEmpty())throw new IllegalAccessException("No Topic Found");

        List<QuestionDto> questionDtoList=questionEntityList.stream().map(QuestionMapper::toDto).toList();

        ListUtils<QuestionDto> listUtils= new ListUtils<>(questionDtoList,questionEntityList.getTotalElements());

        return ResponseUtils.sendSuccess("Question generate successfully", listUtils);


    }

    public Map<String, Object> details(int id) {
        QuestionEntity questionEntity =questionRepo.findById(id).orElseThrow(()->new IllegalArgumentException("invalid id"));
        QuestionDto questionDto= QuestionMapper.toDto(questionEntity);
        return ResponseUtils.sendSuccess("Question details fetch successfully", questionDto);
    }

    @Transactional
    public Map<String, Object> update(QuestionDto questionDto,int userId) throws JsonProcessingException, IllegalAccessException {
        Integer topicId=topicRepo.findByIdAndCratedBy(questionDto.getId(),userId);
        if(topicId==null)throw new IllegalAccessException("question is not found");
        QuestionEntity questionEntity =questionRepo.findById(questionDto.getId()).orElseThrow(()->new IllegalArgumentException("invalid id"));
        questionEntity.setQuestion(questionDto.getQuestion());
        questionEntity.setAnswer(questionDto.getAnswer());
        System.out.println(JsonUtils.objectToJsonString(questionDto.getOptions()));
        questionRepo.save(questionEntity);
        QuestionDto updateQuestionDto=QuestionMapper.toDto(questionEntity);
        return ResponseUtils.sendSuccess("Question details update successfully", updateQuestionDto);
    }

    @Transactional
    public Map<String, Object> publishQuestion(int topicId,int userId) throws IllegalAccessException {
        Integer isTopicExist=topicRepo.findByIdAndCratedBy(topicId,userId);
        if(isTopicExist==null)throw new IllegalAccessException("topic is not found");
        int updateCount= questionRepo.publishQuestion(topicId);
        return ResponseUtils.sendSuccess("Question publish successfully",null);
    }


}
