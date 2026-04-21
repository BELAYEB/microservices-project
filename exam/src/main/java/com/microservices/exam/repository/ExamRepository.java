package com.microservices.exam.repository;

import com.microservices.exam.entity.Exam;
import com.microservices.exam.entity.ExamStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExamRepository extends JpaRepository<Exam, Integer> {
    List<Exam> findByCourseId(Integer courseId);
    List<Exam> findBySchoolId(Integer schoolId);
    List<Exam> findByStatus(ExamStatus status);
    List<Exam> findByCourseIdAndStatus(Integer courseId, ExamStatus status);
}
