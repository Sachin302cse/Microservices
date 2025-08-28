package com.inspironlab.resumeservice.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Experience {

    private String company;
    private String role;
    private int durationInMonths;
    private List<String> skillsUsed;
}
