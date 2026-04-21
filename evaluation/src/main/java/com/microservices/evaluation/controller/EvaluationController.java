package com.microservices.evaluation.controller;

import com.microservices.evaluation.dto.GradeRequest;
import com.microservices.evaluation.dto.StudentReportCard;
import com.microservices.evaluation.entity.Grade;
import com.microservices.evaluation.service.EvaluationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/evaluations")
@RequiredArgsConstructor
public class EvaluationController {
    
    private final EvaluationService service;
    
    @PostMapping
    public ResponseEntity<Grade> saveGrade(@RequestBody GradeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveGrade(request));
    }
    
    @GetMapping
    public ResponseEntity<List<Grade>> findAllGrades() {
        return ResponseEntity.ok(service.findAllGrades());
    }
    
    @GetMapping("/{grade-id}")
    public ResponseEntity<Grade> findGradeById(@PathVariable("grade-id") Integer gradeId) {
        return ResponseEntity.ok(service.findGradeById(gradeId));
    }
    
    @GetMapping("/student/{student-id}")
    public ResponseEntity<List<Grade>> findGradesByStudentId(@PathVariable("student-id") Integer studentId) {
        return ResponseEntity.ok(service.findGradesByStudentId(studentId));
    }
    
    @GetMapping("/exam/{exam-id}")
    public ResponseEntity<List<Grade>> findGradesByExamId(@PathVariable("exam-id") Integer examId) {
        return ResponseEntity.ok(service.findGradesByExamId(examId));
    }
    
    @GetMapping("/course/{course-id}")
    public ResponseEntity<List<Grade>> findGradesByCourseId(@PathVariable("course-id") Integer courseId) {
        return ResponseEntity.ok(service.findGradesByCourseId(courseId));
    }
    
    @GetMapping("/student/{student-id}/report-card")
    public ResponseEntity<StudentReportCard> generateStudentReportCard(@PathVariable("student-id") Integer studentId) {
        return ResponseEntity.ok(service.generateStudentCard(studentId));
    }
    
    @PutMapping("/{grade-id}")
    public ResponseEntity<Grade> updateGrade(@PathVariable("grade-id") Integer gradeId, @RequestBody GradeRequest request) {
        return ResponseEntity.ok(service.updateGrade(gradeId, request));
    }
    
    @DeleteMapping("/{grade-id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteGrade(@PathVariable("grade-id") Integer gradeId) {
        service.deleteGrade(gradeId);
    }
}
