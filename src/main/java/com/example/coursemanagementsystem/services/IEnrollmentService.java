package com.example.coursemanagementsystem.services;


import com.example.coursemanagementsystem.dto.request.EnrollCourseRequest;
import com.example.coursemanagementsystem.dto.response.EnrollmentDetail;
import com.example.coursemanagementsystem.models.Enrollment;

import java.util.List;

public interface IEnrollmentService {
    List<Enrollment> getAll();

    Enrollment getById(Integer id);

    EnrollmentDetail create(EnrollCourseRequest request) throws Exception;

    Enrollment update(Integer id, Enrollment Enrollment);

    Enrollment deleteById(Integer id);
}
