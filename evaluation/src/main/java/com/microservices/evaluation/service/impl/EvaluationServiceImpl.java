package com.microservices.evaluation.service.impl;

import com.microservices.evaluation.client.StudentClient;
import com.microservices.evaluation.dto.GradeRequest;
import com.microservices.evaluation.dto.GradeResponse;
import com.microservices.evaluation.dto.StudentReportCard;
import com.microservices.evaluation.entity.Grade;
import com.microservices.evaluation.mapper.GradeMapper;
import com.microservices.evaluation.repository.GradeRepository;
import com.microservices.evaluation.service.IEvaluationService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EvaluationServiceImpl implements IEvaluationService {

    private final GradeRepository repository;
    private final GradeMapper mapper;
    private final StudentClient studentClient;

    @Override
    public GradeResponse saveGrade(GradeRequest request) {
        if (repository.existsByStudentIdAndExamId(request.getStudentId(), request.getExamId())) {
            throw new IllegalArgumentException("Student already has a grade for this exam");
        }

        var grade = mapper.toEntity(request);
        var savedGrade = repository.save(grade);
        return mapper.toResponse(savedGrade);
    }

    @Override
    public List<GradeResponse> findAllGrades() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public GradeResponse findGradeById(Integer gradeId) {
        var grade = repository.findById(gradeId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Grade not found with ID: " + gradeId));
        return mapper.toResponse(grade);
    }

    @Override
    public List<GradeResponse> findGradesByStudentId(Integer studentId) {
        return repository.findByStudentId(studentId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<GradeResponse> findGradesByExamId(Integer examId) {
        return repository.findByExamId(examId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<GradeResponse> findGradesByCourseId(Integer courseId) {
        return repository.findByCourseId(courseId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public StudentReportCard generateStudentReportCard(Integer studentId) {
        var student = studentClient.findStudentById(studentId);
        var studentName = student.getFirstname() + " " + student.getLastname();
        var grades = repository.findByStudentId(studentId);

        if (grades.isEmpty()) {
            return StudentReportCard.builder()
                    .studentId(studentId)
                    .studentName(studentName)
                    .grades(List.of())
                    .gpa(0.0)
                    .overallGrade("N/A")
                    .build();
        }

        var gradeResponses = grades.stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());

        var avgPercentage = grades.stream()
                .mapToDouble(Grade::getPercentage)
                .average()
                .orElse(0.0);

        var gpa = mapper.calculateGPA(avgPercentage);
        var overallGrade = mapper.calculateGrade(avgPercentage);

        return StudentReportCard.builder()
                .studentId(studentId)
                .studentName(studentName)
                .grades(gradeResponses)
                .gpa(gpa)
                .overallGrade(overallGrade)
                .build();
    }

    @Override
    public GradeResponse updateGrade(Integer gradeId, GradeRequest request) {
        var existingGrade = repository.findById(gradeId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Grade not found with ID: " + gradeId));

        mapper.updateEntityFromRequest(request, existingGrade);

        var updatedGrade = repository.save(existingGrade);
        return mapper.toResponse(updatedGrade);
    }

    @Override
    public void deleteGrade(Integer gradeId) {
        if (!repository.existsById(gradeId)) {
            throw new EntityNotFoundException(
                    "Grade not found with ID: " + gradeId);
        }
        repository.deleteById(gradeId);
    }
}
