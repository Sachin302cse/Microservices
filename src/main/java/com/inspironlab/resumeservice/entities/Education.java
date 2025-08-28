package com.inspironlab.resumeservice.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Education {

    private String degree;
    private String major;
    private double cgpa;
    private int year;
}
