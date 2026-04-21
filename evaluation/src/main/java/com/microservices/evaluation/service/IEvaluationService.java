package com.microservices.evaluation.service;

import com.microservices.evaluation.dto.GradeRequest;
import com.microservices.evaluation.dto.GradeResponse;
import com.microservices.evaluation.dto.StudentReportCard;
import com.microservices.evaluation.entity.Grade;

import java.util.List;

/**
 * Service interface for Evaluation/Grade operations.
 * DIP: Controllers depend on this abstraction, not concrete implementations.
 */
public interface IEvaluationService {

    GradeResponse saveGrade(GradeRequest request);

    List<GradeResponse> findAllGrades();

    GradeResponse findGradeById(Integer gradeId);

    List<GradeResponse> findGradesByStudentId(Integer studentId);

    List<GradeResponse> findGradesByExamId(Integer examId);

    List<GradeResponse> findGradesByCourseId(Integer courseId);

    StudentReportCard generateStudentReportCard(Integer studentId);

    GradeResponse updateGrade(Integer gradeId, GradeRequest request);

    void deleteGrade(Integer gradeId);
}
