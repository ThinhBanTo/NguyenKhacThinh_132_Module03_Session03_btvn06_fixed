package com.example.coursemanagementsystem.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

public class EnrollCourseRequest {
    private Integer id;
    String studentName;
    Integer courseId;
}
