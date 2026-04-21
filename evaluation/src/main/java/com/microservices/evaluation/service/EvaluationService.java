package com.microservices.evaluation.service;

import com.microservices.evaluation.dto.GradeRequest;
import com.microservices.evaluation.dto.GradeResponse;
import com.microservices.evaluation.dto.StudentReportCard;
import com.microservices.evaluation.entity.Grade;
import com.microservices.evaluation.repository.GradeRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EvaluationService {
    
    private final GradeRepository repository;
    
    public Grade saveGrade(GradeRequest request) {
        if (repository.existsByStudentIdAndExamId(request.getStudentId(), request.getExamId())) {
            throw new IllegalArgumentException("Student already has a grade for this exam");
        }
        
        var grade = Grade.builder()
                .studentId(request.getStudentId())
                .examId(request.getExamId())
                .courseId(request.getCourseId())
                .schoolId(request.getSchoolId())
                .score(request.getScore())
                .maxScore(request.getMaxScore())
                .percentage((request.getScore() / request.getMaxScore()) * 100)
                .grade(calculateGrade((request.getScore() / request.getMaxScore()) * 100))
                .remarks(request.getRemarks())
                .gradedDate(LocalDateTime.now())
                .build();
        
        return repository.save(grade);
    }
    
    public List<Grade> findAllGrades() {
        return repository.findAll();
    }
    
    public Grade findGradeById(Integer gradeId) {
        return repository.findById(gradeId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Grade not found with ID: " + gradeId));
    }
    
    public List<Grade> findGradesByStudentId(Integer studentId) {
        return repository.findByStudentId(studentId);
    }
    
    public List<Grade> findGradesByExamId(Integer examId) {
        return repository.findByExamId(examId);
    }
    
    public List<Grade> findGradesByCourseId(Integer courseId) {
        return repository.findByCourseId(courseId);
    }
    
    public StudentReportCard generateStudentReportCard(Integer studentId) {
        var grades = repository.findByStudentId(studentId);
        
        if (grades.isEmpty()) {
            return StudentReportCard.builder()
                    .studentId(studentId)
                    .grades(List.of())
                    .gpa(0.0)
                    .overallGrade("N/A")
                    .build();
        }
        
        var gradeResponses = grades.stream()
                .map(g -> GradeResponse.builder()
                        .examId(g.getExamId())
                        .score(g.getScore())
                        .maxScore(g.getMaxScore())
                        .percentage(g.getPercentage())
                        .grade(g.getGrade())
                        .remarks(g.getRemarks())
                        .build())
                .collect(Collectors.toList());
        
        var avgPercentage = grades.stream()
                .mapToDouble(Grade::getPercentage)
                .average()
                .orElse(0.0);
        
        var gpa = calculateGPA(avgPercentage);
        var overallGrade = calculateGrade(avgPercentage);
        
        return StudentReportCard.builder()
                .studentId(studentId)
                .grades(gradeResponses)
                .gpa(gpa)
                .overallGrade(overallGrade)
                .build();
    }
    
    public Grade updateGrade(Integer gradeId, GradeRequest request) {
        var existingGrade = repository.findById(gradeId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Grade not found with ID: " + gradeId));
        
        existingGrade.setScore(request.getScore());
        existingGrade.setMaxScore(request.getMaxScore());
        existingGrade.setPercentage((request.getScore() / request.getMaxScore()) * 100);
        existingGrade.setGrade(calculateGrade((request.getScore() / request.getMaxScore()) * 100));
        existingGrade.setRemarks(request.getRemarks());
        existingGrade.setGradedDate(LocalDateTime.now());
        
        return repository.save(existingGrade);
    }
    
    public void deleteGrade(Integer gradeId) {
        if (!repository.existsById(gradeId)) {
            throw new EntityNotFoundException(
                    "Grade not found with ID: " + gradeId);
        }
        repository.deleteById(gradeId);
    }
    
    private String calculateGrade(Double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }
    
    private Double calculateGPA(Double percentage) {
        if (percentage >= 90) return 4.0;
        if (percentage >= 80) return 3.5;
        if (percentage >= 70) return 3.0;
        if (percentage >= 60) return 2.5;
        if (percentage >= 50) return 2.0;
        return 0.0;
    }
}
