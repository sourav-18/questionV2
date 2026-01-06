package com.ms.question_service.services;

import com.ms.question_service.dto.TopicDto;
import com.ms.question_service.entity.TopicEntity;
import com.ms.question_service.entity.type.TopicStatus;
import com.ms.question_service.repository.TopicRepo;
import com.ms.question_service.utils.ListUtils;
import com.ms.question_service.validation.TopicValidation;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@AllArgsConstructor
public class TopicService {
    private  final  TopicRepo topicRepo;

    public int create(TopicValidation.CreateBody newTopic,int userId){
        TopicEntity topicEntity=new TopicEntity();
        topicEntity.setDetails(newTopic.getDetails());
        topicEntity.setSubject(newTopic.getSubject());
        topicEntity.setCratedBy(userId);
        TopicEntity topic=topicRepo.save(topicEntity);
        return topic.getId();
    }

    @Transactional
    public void update(TopicValidation.UpdateBody updateTopicData,int userId) throws IllegalAccessException {
        Integer topicId=topicRepo.findByIdAndCratedBy(updateTopicData.getId(),userId);
        if(topicId==null)throw new IllegalAccessException("Id is not found");
        topicRepo.updateById(updateTopicData.getId(),updateTopicData.getSubject(),updateTopicData.getDetails());
    }

    @Transactional
    public void delete(int id,int userId) throws IllegalAccessException {
        Integer topicId=topicRepo.findByIdAndCratedBy(id,userId);
        if(topicId==null)throw new IllegalAccessException("Id is not found");
        int isUpdate=topicRepo.updateStatusById(id, TopicStatus.INACTIVE.name());
        if(isUpdate==0) throw new IllegalAccessException("Id is not found");
    }

    public ListUtils<TopicDto> myTopic(Map<String,String> allParams,int userId) throws IllegalAccessException {
        int page=allParams.get("page")==null?1:Integer.parseInt(allParams.get("page"));
        int limit=allParams.get("limit")==null?10:Integer.parseInt(allParams.get("limit"));
        String sortBy=allParams.get("sortBy")==null?"desc":allParams.get("sortBy");
        Pageable pageable= PageRequest.of(page-1,limit, Sort.by(sortBy.equals("desc")?Sort.Direction.DESC:Sort.Direction.ASC,"id"));

        Page<TopicDto> topicList=topicRepo.findByStatusAndCratedBy(TopicStatus.ACTIVE,userId,pageable);
        if(topicList.isEmpty())throw new IllegalAccessException("No Topic Found");
        return new ListUtils<>(topicList.getContent(),topicList.getTotalElements());

    }

}
