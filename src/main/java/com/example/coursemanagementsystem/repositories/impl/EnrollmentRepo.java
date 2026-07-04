package com.example.coursemanagementsystem.repositories.impl;

import com.example.coursemanagementsystem.models.Enrollment;
import com.example.coursemanagementsystem.repositories.IEnrollmentRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class EnrollmentRepo implements IEnrollmentRepo {
    List<Enrollment> Enrollments= new ArrayList<>();

    @Override
    public List<Enrollment> findAll() {
        return Enrollments;
    }

    @Override
    public Optional<Enrollment> findById(Integer id) {
        if (Enrollments==null)return Optional.empty();
        return Enrollments.stream().filter(Enrollment -> Enrollment.getId().equals(id)).findFirst();
    }

    @Override
    public Enrollment create(Enrollment Enrollment) {
        Enrollments.add(Enrollment);
        return Enrollment;
    }

    @Override
    public Optional<Enrollment> update(Integer id, Enrollment Enrollment) {
        Enrollment Enrollment1 = findById(id).orElse(null);
        if (Enrollment1 == null){
            return Optional.empty();
        }
        Enrollments.remove(Enrollment1);
        Enrollments.add(Enrollment);
        return Optional.of(Enrollment);
    }

    @Override
    public Optional<Enrollment> deleteById(Integer id) {
        Enrollment Enrollment1 = findById(id).orElse(null);
        if (Enrollment1 == null){
            return Optional.empty();
        }
        Enrollments.remove(Enrollment1);
        return Optional.of(Enrollment1);
    }

    //thêm mới b6:

    @Override
    public List<Enrollment> findByCourseId(Integer courseId) {
        return Enrollments.stream().filter(e-> e.getCourseId().equals(courseId)).toList();
    }
}
