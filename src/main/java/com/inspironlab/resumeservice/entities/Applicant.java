package com.inspironlab.resumeservice.entities;

import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
public class Applicant {

    private final String  applicantId;
    private final Personal personal;
    private final List<Education> education;
    private final List<Experience> experience;
    private final List<Project> projects;
}
