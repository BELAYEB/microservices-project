package com.microservices.student;

import com.microservices.student.dto.StudentRequest;
import com.microservices.student.dto.StudentResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentService{

    private final StudentRepository repository;

    public StudentResponse saveStudent(StudentRequest request){
        var student = Student.builder()
                .firstname(request.getFirstname())
                .lastname(request.getLastname())
                .email(request.getEmail())
                .schoolId(request.getSchoolId())
                .build();
        var savedStudent = repository.save(student);
        return mapToResponse(savedStudent);
    }

    public List<StudentResponse>findAllStudents(){
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<StudentResponse>findAllStudentsBySchool(Integer schoolId){
        return repository.findAllBySchoolId(schoolId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public StudentResponse findStudentById(Integer studentId) {
        var student = repository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Student not found with ID: " + studentId));
        return mapToResponse(student);
    }

    public StudentResponse updateStudent(Integer studentId, StudentRequest request) {
        var existingStudent = repository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Student not found with ID: " + studentId));

        existingStudent.setFirstname(request.getFirstname());
        existingStudent.setLastname(request.getLastname());
        existingStudent.setEmail(request.getEmail());
        existingStudent.setSchoolId(request.getSchoolId());

        var updatedStudent = repository.save(existingStudent);
        return mapToResponse(updatedStudent);
    }

    public void deleteStudent(Integer studentId) {
        if (!repository.existsById(studentId)) {
            throw new EntityNotFoundException(
                    "Student not found with ID: " + studentId);
        }
        repository.deleteById(studentId);
    }

    private StudentResponse mapToResponse(Student student) {
        return StudentResponse.builder()
                .id(student.getId())
                .firstname(student.getFirstname())
                .lastname(student.getLastname())
                .email(student.getEmail())
                .schoolId(student.getSchoolId())
                .build();
    }
}