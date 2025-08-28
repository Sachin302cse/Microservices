package com.inspironlab.resumeservice.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EligibleApplicant {

    private String applicantId;
    private String status;
    private List<String> reasons;
}
