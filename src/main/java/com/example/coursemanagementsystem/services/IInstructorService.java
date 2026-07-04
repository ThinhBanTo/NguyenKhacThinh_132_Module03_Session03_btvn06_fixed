package com.example.coursemanagementsystem.services;

import com.example.coursemanagementsystem.dto.response.InstructorDetail;
import com.example.coursemanagementsystem.models.Instructor;

import java.util.List;
import java.util.Optional;

public interface IInstructorService {
    //    List<Instructor> getAll();
    List<InstructorDetail> getAll();

    Instructor getById(Integer id);

    Instructor create(Instructor Instructor);

    Instructor update(Integer id, Instructor Instructor);

    Instructor deleteById(Integer id);
}
