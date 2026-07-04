package com.example.coursemanagementsystem.repositories.impl;

import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.repositories.ICourseRepo;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepo implements ICourseRepo {
    final IInstructorRepo instructorRepo;
    List<Course> courses= new ArrayList<>();

    public CourseRepo(IInstructorRepo instructorRepo) {
        this.instructorRepo = instructorRepo;
    }

    @Override
    public List<Course> findAll() {
        return courses;
    }

    @Override
    public Optional<Course> findById(Integer id) {
        if (courses.isEmpty()) return Optional.empty();
        return courses.stream().filter(course -> course.getId().equals(id)).findFirst();
    }

    @Override
    public Course create(Course course) {
        courses.add(course);
        return course;
    }

    @Override
    public Optional<Course> update(Integer id, Course course) {
        Course course1 = findById(id).orElse(null);
        if (course1 == null){
            return Optional.empty();
        }
        courses.remove(course1);
        courses.add(course);
        return Optional.of(course);
    }

    @Override
    public Optional<Course> deleteById(Integer id) {
        Course course = findById(id).orElse(null);
        if (course == null){
            return Optional.empty();
        }
        courses.remove(course);
        return Optional.of(course);
    }
}
