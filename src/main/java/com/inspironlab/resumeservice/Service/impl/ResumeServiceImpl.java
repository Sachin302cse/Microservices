package com.inspironlab.resumeservice.Service.impl;

import com.inspironlab.resumeservice.Constant.AppConstant;
import com.inspironlab.resumeservice.Service.ResumeService;
import com.inspironlab.resumeservice.entities.Applicant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ResumeServiceImpl implements ResumeService {

    @Autowired
    public KafkaTemplate<String, List<Applicant>> kafkaTemplate;

    @Override
    public String uploadResume(List<Applicant> applicantList) {
        kafkaTemplate.send(AppConstant.TOPIC,applicantList);
        return "List is Send To the Kafka Topic";
    }

}
