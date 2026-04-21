package com.microservices.student.service.impl;

import com.microservices.student.dto.StudentRequest;
import com.microservices.student.dto.StudentResponse;
import com.microservices.student.entity.Student;
import com.microservices.student.mapper.StudentMapper;
import com.microservices.student.repository.StudentRepository;
import com.microservices.student.service.IStudentService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements IStudentService {

    private final StudentRepository repository;
    private final StudentMapper mapper;

    @Override
    public StudentResponse saveStudent(StudentRequest request){
        var student = mapper.toEntity(request);
        var savedStudent = repository.save(student);
        return mapper.toResponse(savedStudent);
    }

    @Override
    public List<StudentResponse> findAllStudents(){
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<StudentResponse> findAllStudentsBySchool(Integer schoolId){
        return repository.findAllBySchoolId(schoolId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentResponse findStudentById(Integer studentId) {
        var student = repository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Student not found with ID: " + studentId));
        return mapper.toResponse(student);
    }

    @Override
    public StudentResponse updateStudent(Integer studentId, StudentRequest request) {
        var existingStudent = repository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Student not found with ID: " + studentId));

        mapper.updateEntityFromRequest(request, existingStudent);

        var updatedStudent = repository.save(existingStudent);
        return mapper.toResponse(updatedStudent);
    }

    @Override
    public void deleteStudent(Integer studentId) {
        if (!repository.existsById(studentId)) {
            throw new EntityNotFoundException(
                    "Student not found with ID: " + studentId);
        }
        repository.deleteById(studentId);
    }
}
