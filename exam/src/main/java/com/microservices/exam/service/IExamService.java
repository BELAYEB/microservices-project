package com.microservices.exam.service;

import com.microservices.exam.dto.ExamRequest;
import com.microservices.exam.dto.ExamResponse;
import com.microservices.exam.entity.ExamStatus;

import java.util.List;

/**
 * Service interface for Exam operations.
 * DIP: Controllers depend on this abstraction, not concrete implementations.
 */
public interface IExamService {

    ExamResponse saveExam(ExamRequest request);

    List<ExamResponse> findAllExams();

    ExamResponse findExamById(Integer examId);

    List<ExamResponse> findExamsByCourseId(Integer courseId);

    List<ExamResponse> findExamsBySchoolId(Integer schoolId);

    List<ExamResponse> findExamsByStatus(ExamStatus status);

    List<ExamResponse> findExamsByCourseIdAndStatus(Integer courseId, ExamStatus status);

    ExamResponse updateExam(Integer examId, ExamRequest request);

    void deleteExam(Integer examId);
}
