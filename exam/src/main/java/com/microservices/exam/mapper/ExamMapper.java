package com.microservices.exam.mapper;

import com.microservices.exam.dto.ExamRequest;
import com.microservices.exam.dto.ExamResponse;
import com.microservices.exam.entity.Exam;
import org.springframework.stereotype.Component;

/**
 * Maps between Exam entity and DTOs.
 * SRP: Service handles business logic, mapper handles data transformation.
 */
@Component
public class ExamMapper {

    public Exam toEntity(ExamRequest request) {
        return Exam.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .type(request.getType())
                .examDate(request.getExamDate())
                .durationMinutes(request.getDurationMinutes())
                .maxScore(request.getMaxScore())
                .courseId(request.getCourseId())
                .schoolId(request.getSchoolId())
                .status(request.getStatus())
                .build();
    }

    public ExamResponse toResponse(Exam exam) {
        return ExamResponse.builder()
                .id(exam.getId())
                .title(exam.getTitle())
                .description(exam.getDescription())
                .type(exam.getType())
                .examDate(exam.getExamDate())
                .durationMinutes(exam.getDurationMinutes())
                .maxScore(exam.getMaxScore())
                .courseId(exam.getCourseId())
                .schoolId(exam.getSchoolId())
                .status(exam.getStatus())
                .build();
    }

    public void updateEntityFromRequest(ExamRequest request, Exam exam) {
        exam.setTitle(request.getTitle());
        exam.setDescription(request.getDescription());
        exam.setType(request.getType());
        exam.setExamDate(request.getExamDate());
        exam.setDurationMinutes(request.getDurationMinutes());
        exam.setMaxScore(request.getMaxScore());
        exam.setCourseId(request.getCourseId());
        exam.setSchoolId(request.getSchoolId());
        exam.setStatus(request.getStatus());
    }
}
