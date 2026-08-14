package com.shanmukh.scms.service;

import com.shanmukh.scms.dto.GradeRequest;
import com.shanmukh.scms.exception.ResourceNotFoundException;
import com.shanmukh.scms.model.Course;
import com.shanmukh.scms.model.Grade;
import com.shanmukh.scms.model.Student;
import com.shanmukh.scms.repository.CourseRepository;
import com.shanmukh.scms.repository.GradeRepository;
import com.shanmukh.scms.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GradeService {

    private final GradeRepository gradeRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public GradeService(GradeRepository gradeRepository, StudentRepository studentRepository, CourseRepository courseRepository) {
        this.gradeRepository = gradeRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    @Transactional(readOnly = true)
    public List<Grade> findByStudent(Long studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    @Transactional
    public Grade recordGrade(GradeRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + request.getStudentId()));
        Course course = courseRepository.findById(request.getCourseId())
                .orElseThrow(() -> new ResourceNotFoundException("Course not found with id: " + request.getCourseId()));

        Grade grade = new Grade();
        grade.setStudent(student);
        grade.setCourse(course);
        grade.setScore(request.getScore());
        return gradeRepository.save(grade);
    }
}
