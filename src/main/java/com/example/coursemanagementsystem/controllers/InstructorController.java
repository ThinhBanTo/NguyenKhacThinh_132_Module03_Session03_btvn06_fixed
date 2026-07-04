package com.example.coursemanagementsystem.controllers;

import com.example.coursemanagementsystem.dto.response.ApiResponse;
import com.example.coursemanagementsystem.dto.response.InstructorDetail;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.services.IInstructorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("instructors")
public class InstructorController {
    private final IInstructorService instructorService;

    public InstructorController(IInstructorService instructorService) {
        this.instructorService = instructorService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<InstructorDetail>>> findAll() {
        List<InstructorDetail> Instructors = instructorService.getAll();
        if (Instructors.isEmpty()) return ResponseEntity.noContent().build();
        return ResponseEntity.ok(new ApiResponse<>(true, "List of Instructors successfully!", Instructors));
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse<Instructor>> findById(@PathVariable Integer id) {
        try {
            Instructor Instructor = instructorService.getById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Instructor successfully!", Instructor));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Instructor>> create(@RequestBody Instructor Instructor) {
        Instructor Instructor1 = instructorService.create(Instructor);
        if (Instructor1 == null) {
            return new ResponseEntity<>(new ApiResponse<>(false, "Instructor cant be created!", null), HttpStatus.NOT_FOUND);
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Create Instructor successfully!", Instructor));
    }

    @PutMapping("{id}")
    public ResponseEntity<ApiResponse<Instructor>> update(@PathVariable Integer id, @RequestBody Instructor Instructor) {
        try {
            Instructor Instructor1 = instructorService.update(id, Instructor);
            return ResponseEntity.ok(new ApiResponse<>(true, "Update Instructor successfully!", Instructor));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse<Instructor>> delete(@PathVariable Integer id) {
        try {
            Instructor Instructor1 = instructorService.deleteById(id);
            return ResponseEntity.ok(new ApiResponse<>(true, "Delete Instructor successfully!", Instructor1));
        } catch (ResourceNotFoundException e) {
            return new ResponseEntity<>(new ApiResponse<>(false, e.getMessage(), null), HttpStatus.NOT_FOUND);
        }
    }
}
