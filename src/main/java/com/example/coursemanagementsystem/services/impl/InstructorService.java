package com.example.coursemanagementsystem.services.impl;

import com.example.coursemanagementsystem.dto.response.InstructorDetail;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.IEnrollmentRepo;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import com.example.coursemanagementsystem.services.IInstructorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorService implements IInstructorService {
    private final IInstructorRepo instructorRepo;
    private final IEnrollmentRepo enrollmentRepo;

    public InstructorService(IInstructorRepo instructorRepo, IEnrollmentRepo enrollmentRepo) {
        this.instructorRepo = instructorRepo;
        this.enrollmentRepo = enrollmentRepo;
    }

    @Override
//    public List<Instructor> getAll() {
//        return instructorRepo.findAll();
//    }
    public List<InstructorDetail> getAll() {
        List<InstructorDetail> filteredInstructors = new ArrayList<>();
        for (Instructor instructor : instructorRepo.findAll()) {
            List<Course> filterCourses = new ArrayList<>();
            List<Course> courses = instructor.getCourses();
            if (courses!=null) {
                for (Course course : courses) {
                    //lỗi 1: instructor.getCourses có thể null--> nếu nó null tạo nó 1 list mới
                /*
                dk1: course có status: active
                dk2: course có ít nhất 1 enrollment  (gọi lên enrollmentRepo)  --> tạo thêm findByCourseId ở EnrollmentRepo
                 */
                    if ("ACTIVE".equalsIgnoreCase(course.getStatus())
                            && !enrollmentRepo.findByCourseId(course.getId()).isEmpty()) {
                        filterCourses.add(course);
                    }
                }
            }
            //thêm các dạng InstructorDetail (respone)
            filteredInstructors.add(new InstructorDetail(instructor.getId(),instructor.getName(),instructor.getEmail(),filterCourses));
        }
        return filteredInstructors;
    }

    @Override
    public Instructor getById(Integer id) {
        //nhận xử lí exception từ repo sau đó ném tiếp lên tầng Controller xử lý
        return instructorRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Instructor not found"));
    }
    @Override
    public Instructor create(Instructor Instructor) {
        return instructorRepo.create(Instructor);
    }
    @Override
    public Instructor update(Integer id, Instructor Instructor) {
        return  instructorRepo.update(id, Instructor).orElseThrow(()->new ResourceNotFoundException("Instructor not found"));
    }

    @Override
    public Instructor deleteById(Integer id) {
        return  instructorRepo.deleteById(id).orElseThrow(()->new ResourceNotFoundException("Instructor not found"));
    }
}
