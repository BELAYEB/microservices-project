package com.microservices.evaluation.repository;

import com.microservices.evaluation.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Integer> {
    List<Grade> findByStudentId(Integer studentId);
    List<Grade> findByExamId(Integer examId);
    List<Grade> findByCourseId(Integer courseId);
    List<Grade> findBySchoolId(Integer schoolId);
    List<Grade> findByStudentIdAndCourseId(Integer studentId, Integer courseId);
    Boolean existsByStudentIdAndExamId(Integer studentId, Integer examId);
}
