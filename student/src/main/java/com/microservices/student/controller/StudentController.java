package com.microservices.student.controller;

import com.microservices.student.dto.StudentRequest;
import com.microservices.student.dto.StudentResponse;
import com.microservices.student.service.IStudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
@RequiredArgsConstructor
public class StudentController{

    private final IStudentService service;

    @PostMapping
    public ResponseEntity<StudentResponse> save(@RequestBody @Valid StudentRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveStudent(request));
    }

    @GetMapping
    public ResponseEntity<List<StudentResponse>>findAllStudents(){
        return ResponseEntity.ok(service.findAllStudents());
    }

    @GetMapping("/{student-id}")
    public ResponseEntity<StudentResponse> findStudentById(@PathVariable("student-id") Integer studentId){
        return ResponseEntity.ok(service.findStudentById(studentId));
    }

    @GetMapping("/school/{school-id}")
    public ResponseEntity<List<StudentResponse>> findAllStudentsBySchool(@PathVariable("school-id") Integer schoolId){
        return ResponseEntity.ok(service.findAllStudentsBySchool(schoolId));
    }

    @PutMapping("/{student-id}")
    public ResponseEntity<StudentResponse> update(@PathVariable("student-id") Integer studentId, @RequestBody @Valid StudentRequest request){
        return ResponseEntity.ok(service.updateStudent(studentId, request));
    }

    @DeleteMapping("/{student-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("student-id") Integer studentId){
        service.deleteStudent(studentId);
    }
}
