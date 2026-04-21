package com.microservices.school.service.impl;

import com.microservices.school.client.StudentClient;
import com.microservices.school.dto.FullSchoolResponse;
import com.microservices.school.dto.SchoolRequest;
import com.microservices.school.dto.SchoolResponse;
import com.microservices.school.mapper.SchoolMapper;
import com.microservices.school.repository.SchoolRepository;
import com.microservices.school.service.ISchoolService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SchoolServiceImpl implements ISchoolService {

    private final SchoolRepository repository;
    private final StudentClient client;
    private final SchoolMapper mapper;

    @Override
    public SchoolResponse saveSchool(SchoolRequest request) {
        var school = mapper.toEntity(request);
        var savedSchool = repository.save(school);
        return mapper.toResponse(savedSchool);
    }

    @Override
    public List<SchoolResponse> findAllSchools() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public SchoolResponse findSchoolById(Integer schoolId) {
        var school = repository.findById(schoolId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "School not found with ID: " + schoolId));
        return mapper.toResponse(school);
    }

    @Override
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

    @Override
    public SchoolResponse updateSchool(Integer schoolId, SchoolRequest request) {
        var existingSchool = repository.findById(schoolId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "School not found with ID: " + schoolId));

        mapper.updateEntityFromRequest(request, existingSchool);

        var updatedSchool = repository.save(existingSchool);
        return mapper.toResponse(updatedSchool);
    }

    @Override
    public void deleteSchool(Integer schoolId) {
        if (!repository.existsById(schoolId)) {
            throw new EntityNotFoundException(
                    "School not found with ID: " + schoolId);
        }
        repository.deleteById(schoolId);
    }
}
