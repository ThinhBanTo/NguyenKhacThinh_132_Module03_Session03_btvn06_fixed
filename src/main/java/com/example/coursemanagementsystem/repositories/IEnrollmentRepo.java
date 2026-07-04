package com.example.coursemanagementsystem.repositories;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Enrollment;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface IEnrollmentRepo {
    List<Enrollment> findAll();
    Optional<Enrollment> findById(Integer id);
    Enrollment create(Enrollment enrollment);
    Optional<Enrollment> update(Integer id, Enrollment enrollment);
    Optional<Enrollment> deleteById(Integer id);

    //thêm mới b6:
    List<Enrollment> findByCourseId(Integer courseId);
}
