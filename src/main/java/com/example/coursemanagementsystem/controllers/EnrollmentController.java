package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.dto.request.EnrollCourseRequest;
import com.example.coursemanagementsystem.dto.response.ApiResponse;
import com.example.coursemanagementsystem.dto.response.EnrollmentDetail;
import com.example.coursemanagementsystem.exceptions.BusinessException;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Enrollment;
import com.example.coursemanagementsystem.services.IEnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("enrollments")
public class EnrollmentController {
    private final IEnrollmentService enrollmentService;

    public EnrollmentController(IEnrollmentService enrollmentService) {
        this.enrollmentService = enrollmentService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Enrollment>>> findAll() {
        List<Enrollment> Enrollments = enrollmentService.getAll();
        if (Enrollments.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(new ApiResponse<>(true, "List of Enrollments successfully!", Enrollments));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Enrollment>> findById(@PathVariable Integer id) {
        try {
            Enrollment Enrollment = enrollmentService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Enrollment successfully!", Enrollment));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping("/enroll-course")
    public ResponseEntity<ApiResponse<EnrollmentDetail>> create(@RequestBody EnrollCourseRequest EnrollCourseRequest) throws Exception {
        try {
            EnrollmentDetail Enrollment1 = enrollmentService.create(EnrollCourseRequest);
            return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Create Enrollment successfully!", Enrollment1));
        } catch (ResourceNotFoundException | BusinessException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<Enrollment>> update(@PathVariable Integer id, @RequestBody Enrollment
            Enrollment) {
        try {
            Enrollment Enrollment1 = enrollmentService.update(id, Enrollment);
            return ResponseEntity.ok(new ApiResponse<>(true, "Update Enrollment successfully!", Enrollment));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Enrollment>> delete(@PathVariable Integer id) {
        try {
            Enrollment Enrollment1 = enrollmentService.deleteById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Delete Enrollment successfully!", Enrollment1));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }
}
