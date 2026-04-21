package com.microservices.course.repository;

import com.microservices.course.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Integer> {
    List<Course> findBySchoolId(Integer schoolId);
    Boolean existsByCode(String code);
}
