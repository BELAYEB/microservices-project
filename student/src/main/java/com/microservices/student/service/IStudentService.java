package com.microservices.student.service;

import com.microservices.student.dto.StudentRequest;
import com.microservices.student.dto.StudentResponse;

import java.util.List;

/**
 * Service interface for Student operations.
 * DIP: Controllers depend on this abstraction, not concrete implementations.
 */
public interface IStudentService {

    StudentResponse saveStudent(StudentRequest request);

    List<StudentResponse> findAllStudents();

    StudentResponse findStudentById(Integer studentId);

    List<StudentResponse> findAllStudentsBySchool(Integer schoolId);

    StudentResponse updateStudent(Integer studentId, StudentRequest request);

    void deleteStudent(Integer studentId);
}
