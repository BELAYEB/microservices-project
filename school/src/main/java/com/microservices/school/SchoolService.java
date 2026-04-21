package com.microservices.school;

import com.microservices.school.client.StudentClient;
import com.microservices.school.dto.FullSchoolResponse;
import com.microservices.school.dto.SchoolRequest;
import com.microservices.school.dto.SchoolResponse;
import com.microservices.school.SchoolRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchoolService {
    private final SchoolRepository repository;
    private final StudentClient client;

    public SchoolResponse saveSchool(SchoolRequest request) {
        var school = School.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
        var savedSchool = repository.save(school);
        return mapToResponse(savedSchool);
    }

    public List<SchoolResponse> findAllSchools() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public SchoolResponse findSchoolById(Integer schoolId) {
        var school = repository.findById(schoolId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "School not found with ID: " + schoolId));
        return mapToResponse(school);
    }

    public FullSchoolResponse findSchoolWithStudents(Integer schoolId) {
        var school = findSchoolById(schoolId);
        var students = client.findAllStudentsBySchool(schoolId);
        return FullSchoolResponse.builder()
                .id(school.getId())
                .name(school.getName())
                .email(school.getEmail())
                .students(students)
                .build();
    }

    public SchoolResponse updateSchool(Integer schoolId, SchoolRequest request) {
        var existingSchool = repository.findById(schoolId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "School not found with ID: " + schoolId));

        existingSchool.setName(request.getName());
        existingSchool.setEmail(request.getEmail());

        var updatedSchool = repository.save(existingSchool);
        return mapToResponse(updatedSchool);
    }

    public void deleteSchool(Integer schoolId) {
        if (!repository.existsById(schoolId)) {
            throw new EntityNotFoundException(
                    "School not found with ID: " + schoolId);
        }
        repository.deleteById(schoolId);
    }

    private SchoolResponse mapToResponse(School school) {
        return SchoolResponse.builder()
                .id(school.getId())
                .name(school.getName())
                .email(school.getEmail())
                .build();
    }
}