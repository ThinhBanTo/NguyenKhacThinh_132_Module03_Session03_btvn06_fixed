package com.example.coursemanagementsystem.services.impl;
import com.example.coursemanagementsystem.dto.request.EnrollCourseRequest;
import com.example.coursemanagementsystem.dto.response.EnrollmentDetail;
import com.example.coursemanagementsystem.exceptions.BusinessException;
import com.example.coursemanagementsystem.exceptions.ResourceNotFoundException;
import com.example.coursemanagementsystem.models.Course;
import com.example.coursemanagementsystem.models.Enrollment;
import com.example.coursemanagementsystem.repositories.ICourseRepo;
import com.example.coursemanagementsystem.repositories.IEnrollmentRepo;
import com.example.coursemanagementsystem.repositories.impl.InstructorRepo;
import com.example.coursemanagementsystem.services.IEnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EnrollmentService implements IEnrollmentService {
    private final IEnrollmentRepo EnrollmentRepo;
    private final ICourseRepo CourseRepo;
    private final InstructorRepo instructorRepo;

    @Autowired
    public EnrollmentService(IEnrollmentRepo enrollmentRepo, ICourseRepo courseRepo, InstructorRepo instructorRepo) {
        EnrollmentRepo = enrollmentRepo;
        CourseRepo = courseRepo;
        this.instructorRepo = instructorRepo;
    }

    @Override
    public List<Enrollment> getAll() {
        return EnrollmentRepo.findAll();
    }

    @Override
    public Enrollment getById(Integer id) {
        return  EnrollmentRepo.findById(id).orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));
    }
    @Override
//    public Enrollment create(Enrollment Enrollment) {
//        if  (Enrollment == null || CourseRepo.findById(Enrollment.getCourseId()) == null)
//            return null;
//        return EnrollmentRepo.create(Enrollment);
//    }
    public EnrollmentDetail create(EnrollCourseRequest request) throws Exception {
        //dk1: courseid không tồn tại
        Course course = CourseRepo.findById(request.getCourseId()).orElseThrow(()-> new ResourceNotFoundException("Course not found"));
        //dk2: inactive:
        if (!"ACTIVE".equalsIgnoreCase(course.getStatus())) {   //cho active lên trước (nếu get status có null vẫn trả false (ngc lại trả null)
            throw new BusinessException("Cannot enroll in an inactive course");
        }
        //dk3: instructorId không tồn tại
        instructorRepo.findById(course.getInstructorId()).orElseThrow(()-> new ResourceNotFoundException("Instructor not found"));

        //thoa man ca 3 dk
        Enrollment enrollment = new Enrollment(request.getId(),request.getStudentName(),request.getCourseId());
        EnrollmentRepo.create(enrollment);

        //return lại dạng detail
        return new EnrollmentDetail(enrollment.getId(),enrollment.getStudentName(),course);
    }
    @Override
    public Enrollment update(Integer id, Enrollment Enrollment) {
        return  EnrollmentRepo.update(id, Enrollment).orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));
    }

    @Override
    public Enrollment deleteById(Integer id) {
        return  EnrollmentRepo.deleteById(id).orElseThrow(()-> new ResourceNotFoundException("Enrollment not found"));
    }
}
