package com.inspironlab.resumeservice.Controller;



import com.inspironlab.resumeservice.Service.ResumeService;
import com.inspironlab.resumeservice.entities.Applicant;
import com.inspironlab.resumeservice.entities.EligibleApplicant;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/resume/submitAll")
@Slf4j
public class ResumeController {

    @Autowired
    private  ResumeService resumeService;

    @PostMapping
    public ResponseEntity<String> uploadResume(@RequestBody List<Applicant> applicantList)
    {
         log.info(applicantList.toString());
         String applicants = resumeService.uploadResume(applicantList);
        return new ResponseEntity<>(applicants, HttpStatusCode.valueOf(200));
    }
}
