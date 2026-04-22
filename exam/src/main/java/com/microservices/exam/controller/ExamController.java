package com.microservices.exam.controller;

import com.microservices.exam.dto.ExamRequest;
import com.microservices.exam.dto.ExamResponse;
import com.microservices.exam.entity.ExamStatus;
import com.microservices.exam.service.IExamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/exams")
@RequiredArgsConstructor
public class ExamController {

    private final IExamService service;

    @PostMapping
    public ResponseEntity<ExamResponse> saveExam(@RequestBody @Valid ExamRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveExam(request));
    }

    @GetMapping
    public ResponseEntity<List<ExamResponse>> findAllExams() {
        return ResponseEntity.ok(service.findAllExams());
    }

    @GetMapping("/{exam-id}")
    public ResponseEntity<ExamResponse> findExamById(@PathVariable("exam-id") Integer examId) {
        return ResponseEntity.ok(service.findExamById(examId));
    }

    @GetMapping("/course/{course-id}")
    public ResponseEntity<List<ExamResponse>> findExamsByCourseId(@PathVariable("course-id") Integer courseId) {
        return ResponseEntity.ok(service.findExamsByCourseId(courseId));
    }

    @GetMapping("/school/{school-id}")
    public ResponseEntity<List<ExamResponse>> findExamsBySchoolId(@PathVariable("school-id") Integer schoolId) {
        return ResponseEntity.ok(service.findExamsBySchoolId(schoolId));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<ExamResponse>> findExamsByStatus(@PathVariable("status") ExamStatus status) {
        return ResponseEntity.ok(service.findExamsByStatus(status));
    }

    @GetMapping("/course/{course-id}/status/{status}")
    public ResponseEntity<List<ExamResponse>> findExamsByCourseIdAndStatus(
            @PathVariable("course-id") Integer courseId,
            @PathVariable("status") ExamStatus status) {
        return ResponseEntity.ok(service.findExamsByCourseIdAndStatus(courseId, status));
    }

    @PutMapping("/{exam-id}")
    public ResponseEntity<ExamResponse> updateExam(@PathVariable("exam-id") Integer examId, @RequestBody @Valid ExamRequest request) {
        return ResponseEntity.ok(service.updateExam(examId, request));
    }

    @DeleteMapping("/{exam-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteExam(@PathVariable("exam-id") Integer examId) {
        service.deleteExam(examId);
    }
}
