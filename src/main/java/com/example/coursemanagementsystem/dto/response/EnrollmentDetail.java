package com.example.coursemanagementsystem.dto.response;

import com.example.coursemanagementsystem.models.Course;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class EnrollmentDetail {
    private Integer id;
    String studentName;
    Course course;
}
