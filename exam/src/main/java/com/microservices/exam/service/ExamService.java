package com.microservices.exam.service;

import com.microservices.exam.dto.ExamRequest;
import com.microservices.exam.dto.ExamResponse;
import com.microservices.exam.entity.Exam;
import com.microservices.exam.entity.ExamStatus;
import com.microservices.exam.repository.ExamRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamService {

    private final ExamRepository repository;

    public ExamResponse saveExam(ExamRequest request) {
        var exam = Exam.builder()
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
        var savedExam = repository.save(exam);
        return mapToResponse(savedExam);
    }

    public List<ExamResponse> findAllExams() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ExamResponse findExamById(Integer examId) {
        return repository.findById(examId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Exam not found with ID: " + examId));
    }

    public List<ExamResponse> findExamsByCourseId(Integer courseId) {
        return repository.findByCourseId(courseId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ExamResponse> findExamsBySchoolId(Integer schoolId) {
        return repository.findBySchoolId(schoolId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ExamResponse> findExamsByStatus(ExamStatus status) {
        return repository.findByStatus(status).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public List<ExamResponse> findExamsByCourseIdAndStatus(Integer courseId, ExamStatus status) {
        return repository.findByCourseIdAndStatus(courseId, status).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public ExamResponse updateExam(Integer examId, ExamRequest request) {
        var existingExam = repository.findById(examId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Exam not found with ID: " + examId));

        existingExam.setTitle(request.getTitle());
        existingExam.setDescription(request.getDescription());
        existingExam.setType(request.getType());
        existingExam.setExamDate(request.getExamDate());
        existingExam.setDurationMinutes(request.getDurationMinutes());
        existingExam.setMaxScore(request.getMaxScore());
        existingExam.setCourseId(request.getCourseId());
        existingExam.setSchoolId(request.getSchoolId());
        existingExam.setStatus(request.getStatus());

        var updatedExam = repository.save(existingExam);
        return mapToResponse(updatedExam);
    }

    public void deleteExam(Integer examId) {
        if (!repository.existsById(examId)) {
            throw new EntityNotFoundException(
                    "Exam not found with ID: " + examId);
        }
        repository.deleteById(examId);
    }

    private ExamResponse mapToResponse(Exam exam) {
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
}
