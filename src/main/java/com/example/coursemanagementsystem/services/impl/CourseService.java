package com.example.coursemanagementsystem.services.impl;

import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import com.example.coursemanagementsystem.repositories.impl.CourseRepo;
import com.example.coursemanagementsystem.services.ICourseService;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService implements ICourseService {
    private final CourseRepo courseRepo;
    private final IInstructorRepo instructorRepo;

    @Autowired
    public CourseService(CourseRepo courseRepo, IInstructorRepo instructorRepo) {
        this.courseRepo = courseRepo;
        this.instructorRepo = instructorRepo;
    }

    @Override
    public List<Course> getAll() {
        return courseRepo.findAll();
    }

    @Override
    public Course getById(Integer id) {
        return courseRepo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    @Override
    public Course create(Course course) {
        if (instructorRepo.findById(course.getInstructorId()).isEmpty()) return null;

        //thêm cho bài 6: khi tạo course ném nó vào List course của InstructorId đó
        Course newCourse = courseRepo.create(course);
        Instructor instructor = instructorRepo.findById(course.getInstructorId()).orElseThrow(() -> new ResourceNotFoundException("Instructor not found"));
        //trường hợp danh sách null
        List<Course> courses = instructor.getCourses();
        if (courses != null) {
            courses.add(newCourse);
        }
        return newCourse;
    }

    @Override
    public Course update(Integer id, Course course) {
        return courseRepo.update(id, course).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }

    @Override
    public Course deleteById(Integer id) {
        return courseRepo.deleteById(id).orElseThrow(() -> new ResourceNotFoundException("Course not found"));
    }
}
