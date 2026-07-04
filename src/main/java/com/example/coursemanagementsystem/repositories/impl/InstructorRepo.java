package com.example.coursemanagementsystem.repositories.impl;

import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepo implements IInstructorRepo {
    List<Instructor> Instructors= new ArrayList<>();

    @Override
    public List<Instructor> findAll() {
        //nhiệm vụ lấy toàn bộ danh sách, xử lý nghiệp vụ ở (service)
        return Instructors;
    }

    @Override
    public Optional<Instructor> findById(Integer id) {
        //optional: coi như 1 cái hộp chứa cả trg hợp null cũng đc
        if (Instructors==null)return Optional.empty();
        return Instructors.stream().filter(Instructor -> Instructor.getId().equals(id)).findFirst();
    }

    @Override
    public Instructor create(Instructor Instructor) {
        Instructors.add(Instructor);
        return Instructor;
    }

    @Override
    public Optional<Instructor> update(Integer id, Instructor Instructor) {
        Instructor existInstructor = findById(id).orElse(null);
        if(existInstructor==null)return Optional.empty();
        Instructors.remove(existInstructor);
        Instructors.add(Instructor);
        return Optional.of(Instructor);
    }

    @Override
    public Optional<Instructor> deleteById(Integer id) {
        Instructor existInstructor = findById(id).orElse(null);
        if(existInstructor==null)return Optional.empty();
        Instructors.remove(existInstructor);
        return Optional.of(existInstructor);
    }
}
