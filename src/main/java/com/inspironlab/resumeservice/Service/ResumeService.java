package com.inspironlab.resumeservice.Service;

import com.inspironlab.resumeservice.entities.Applicant;
import com.inspironlab.resumeservice.entities.EligibleApplicant;
import java.util.List;

public interface ResumeService  {

    String uploadResume(List<Applicant> applicantList);
}
