package com.microservices.exam.service.impl;

import com.microservices.exam.dto.ExamRequest;
import com.microservices.exam.dto.ExamResponse;
import com.microservices.exam.entity.ExamStatus;
import com.microservices.exam.mapper.ExamMapper;
import com.microservices.exam.repository.ExamRepository;
import com.microservices.exam.service.IExamService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExamServiceImpl implements IExamService {

    private final ExamRepository repository;
    private final ExamMapper mapper;

    @Override
    public ExamResponse saveExam(ExamRequest request) {
        var exam = mapper.toEntity(request);
        var savedExam = repository.save(exam);
        return mapper.toResponse(savedExam);
    }

    @Override
    public List<ExamResponse> findAllExams() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ExamResponse findExamById(Integer examId) {
        return repository.findById(examId)
                .map(mapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Exam not found with ID: " + examId));
    }

    @Override
    public List<ExamResponse> findExamsByCourseId(Integer courseId) {
        return repository.findByCourseId(courseId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExamResponse> findExamsBySchoolId(Integer schoolId) {
        return repository.findBySchoolId(schoolId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExamResponse> findExamsByStatus(ExamStatus status) {
        return repository.findByStatus(status).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ExamResponse> findExamsByCourseIdAndStatus(Integer courseId, ExamStatus status) {
        return repository.findByCourseIdAndStatus(courseId, status).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ExamResponse updateExam(Integer examId, ExamRequest request) {
        var existingExam = repository.findById(examId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Exam not found with ID: " + examId));

        mapper.updateEntityFromRequest(request, existingExam);

        var updatedExam = repository.save(existingExam);
        return mapper.toResponse(updatedExam);
    }

    @Override
    public void deleteExam(Integer examId) {
        if (!repository.existsById(examId)) {
            throw new EntityNotFoundException(
                    "Exam not found with ID: " + examId);
        }
        repository.deleteById(examId);
    }
}
