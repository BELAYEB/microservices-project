package com.microservices.course.service;

import com.microservices.course.dto.CourseRequest;
import com.microservices.course.dto.CourseResponse;

import java.util.List;

/**
 * Service interface for Course operations.
 * DIP: Controllers depend on this abstraction, not concrete implementations.
 */
public interface ICourseService {

    CourseResponse saveCourse(CourseRequest request);

    List<CourseResponse> findAllCourses();

    CourseResponse findCourseById(Integer courseId);

    List<CourseResponse> findCoursesBySchoolId(Integer schoolId);

    CourseResponse updateCourse(Integer courseId, CourseRequest request);

    void deleteCourse(Integer courseId);
}
