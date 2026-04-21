package com.microservices.student.mapper;

import com.microservices.student.dto.StudentRequest;
import com.microservices.student.dto.StudentResponse;
import com.microservices.student.entity.Student;
import org.springframework.stereotype.Component;

/**
 * Maps between Student entity and DTOs.
 * Extracted from service layer to enforce SRP — services handle business logic,
 * mappers handle data transformation.
 */
@Component
public class StudentMapper {

    public Student toEntity(StudentRequest request) {
        return Student.builder()
                .firstname(request.getFirstname())
                .lastname(request.getLastname())
                .email(request.getEmail())
                .schoolId(request.getSchoolId())
                .build();
    }

    public StudentResponse toResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .firstname(student.getFirstname())
                .lastname(student.getLastname())
                .email(student.getEmail())
                .schoolId(student.getSchoolId())
                .build();
    }

    public void updateEntityFromRequest(StudentRequest request, Student student) {
        student.setFirstname(request.getFirstname());
        student.setLastname(request.getLastname());
        student.setEmail(request.getEmail());
        student.setSchoolId(request.getSchoolId());
    }
}
