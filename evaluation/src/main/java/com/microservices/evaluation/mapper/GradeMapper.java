package com.microservices.evaluation.mapper;

import com.microservices.evaluation.dto.GradeRequest;
import com.microservices.evaluation.dto.GradeResponse;
import com.microservices.evaluation.entity.Grade;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

/**
 * Maps between Grade entity and DTOs.
 * SRP: Service handles business logic, mapper handles data transformation.
 */
@Component
public class GradeMapper {

    public Grade toEntity(GradeRequest request) {
        double percentage = (request.getScore() / request.getMaxScore()) * 100;
        return Grade.builder()
                .studentId(request.getStudentId())
                .examId(request.getExamId())
                .courseId(request.getCourseId())
                .schoolId(request.getSchoolId())
                .score(request.getScore())
                .maxScore(request.getMaxScore())
                .percentage(percentage)
                .grade(calculateGrade(percentage))
                .remarks(request.getRemarks())
                .gradedDate(LocalDateTime.now())
                .build();
    }

    public GradeResponse toResponse(Grade grade) {
        return GradeResponse.builder()
                .id(grade.getId())
                .studentId(grade.getStudentId())
                .examId(grade.getExamId())
                .courseId(grade.getCourseId())
                .schoolId(grade.getSchoolId())
                .score(grade.getScore())
                .maxScore(grade.getMaxScore())
                .percentage(grade.getPercentage())
                .grade(grade.getGrade())
                .remarks(grade.getRemarks())
                .gradedDate(grade.getGradedDate())
                .build();
    }

    public void updateEntityFromRequest(GradeRequest request, Grade grade) {
        double percentage = (request.getScore() / request.getMaxScore()) * 100;
        grade.setScore(request.getScore());
        grade.setMaxScore(request.getMaxScore());
        grade.setPercentage(percentage);
        grade.setGrade(calculateGrade(percentage));
        grade.setRemarks(request.getRemarks());
        grade.setGradedDate(LocalDateTime.now());
    }

    public String calculateGrade(Double percentage) {
        if (percentage >= 90) return "A+";
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        return "F";
    }

    public Double calculateGPA(Double percentage) {
        if (percentage >= 90) return 4.0;
        if (percentage >= 80) return 3.5;
        if (percentage >= 70) return 3.0;
        if (percentage >= 60) return 2.5;
        if (percentage >= 50) return 2.0;
        return 0.0;
    }
}
