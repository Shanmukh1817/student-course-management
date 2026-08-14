package com.shanmukh.scms.controller;

import com.shanmukh.scms.dto.GradeRequest;
import com.shanmukh.scms.model.Grade;
import com.shanmukh.scms.service.GradeService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/grades")
public class GradeController {

    private final GradeService gradeService;

    public GradeController(GradeService gradeService) {
        this.gradeService = gradeService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Grade record(@Valid @RequestBody GradeRequest request) {
        return gradeService.recordGrade(request);
    }

    @GetMapping("/student/{studentId}")
    public List<Grade> getByStudent(@PathVariable Long studentId) {
        return gradeService.findByStudent(studentId);
    }
}
