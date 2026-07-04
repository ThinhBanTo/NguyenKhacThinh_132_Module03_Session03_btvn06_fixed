package com.example.coursemanagementsystem.dto.response;

import com.example.coursemanagementsystem.models.Course;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class InstructorDetail {
    private Integer id;
    private String name;
    private String email;
    private List<Course> Courses = new ArrayList<>();

}
