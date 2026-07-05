package com.example.coursemanagementsystem.services.impl;

import com.example.coursemanagementsystem.dto.response.InstructorDetail;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Instructor;
import com.example.coursemanagementsystem.repositories.ICourseRepo;
import com.example.coursemanagementsystem.repositories.IEnrollmentRepo;
import com.example.coursemanagementsystem.repositories.IInstructorRepo;
import com.example.coursemanagementsystem.services.IInstructorService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class InstructorService implements IInstructorService {
    private final IInstructorRepo instructorRepo;
    private final ICourseRepo courseRepo;
    private final IEnrollmentRepo enrollmentRepo;


    public InstructorService(IInstructorRepo instructorRepo, ICourseRepo courseRepo, IEnrollmentRepo enrollmentRepo) {
        this.instructorRepo = instructorRepo;
        this.courseRepo = courseRepo;
        this.enrollmentRepo = enrollmentRepo;
    }

    @Override
//    public List<Instructor> getAll() {
//        return instructorRepo.findAll();
//    }
    public List<InstructorDetail> getAll() {
        List<InstructorDetail> Instructors = new ArrayList<>();    //lưu mẫu InstructorRespone
        /*
        logic:
        - Lấy tất cả courses ra (lưu 1 lần)
        - Lặp mỗi instructor:
            + Lặp mỗi courses (nếu có instructorId trùng của instructor) --> kiểm tra điều kiện enrollment
            + Nếu ok thì lưu vào list course mới tạo
         */
        List<Course> allCourses= courseRepo.findAll();
        for (Instructor instructor : instructorRepo.findAll()) {
            List<Course> filterCourses = new ArrayList<>();
            if (allCourses!=null) {
                for (Course course : allCourses) {
                    //lỗi 1: instructor.getCourses có thể null--> nếu nó null tạo nó 1 list mới
                /*
                dk1: course có instructorId tương ứng
                dk1: course có status: active
                dk2: course có ít nhất 1 enrollment  (gọi lên enrollmentRepo)  --> tạo thêm findByCourseId ở EnrollmentRepo
                 */
                    if ( course.getId().equals(instructor.getId())
                            && "ACTIVE".equalsIgnoreCase(course.getStatus())
                            && !enrollmentRepo.findByCourseId(course.getId()).isEmpty()) {
                        filterCourses.add(course);
                    }
                }
            }
            //thêm các dạng InstructorDetail (respone)
            Instructors.add(new InstructorDetail(instructor.getId(),instructor.getName(),instructor.getEmail(),filterCourses));
        }
        return Instructors;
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
