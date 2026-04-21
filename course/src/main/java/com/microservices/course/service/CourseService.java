package com.microservices.course.service;

import com.microservices.course.dto.CourseRequest;
import com.microservices.course.dto.CourseResponse;
import com.microservices.course.entity.Course;
import com.microservices.course.repository.CourseRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository repository;

    public CourseResponse saveCourse(CourseRequest request) {
        if (repository.existsByCode(request.getCode())) {
            throw new IllegalArgumentException("Course code already exists: " + request.getCode());
        }
        var course = Course.builder()
                .name(request.getName())
                .code(request.getCode())
                .description(request.getDescription())
                .credits(request.getCredits())
                .schoolId(request.getSchoolId())
                .build();
        var savedCourse = repository.save(course);
        return mapToResponse(savedCourse);
    }

    public List<CourseResponse> findAllCourses() {
        return repository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CourseResponse findCourseById(Integer courseId) {
        return repository.findById(courseId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Course not found with ID: " + courseId));
    }

    public List<CourseResponse> findCoursesBySchoolId(Integer schoolId) {
        return repository.findBySchoolId(schoolId).stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public CourseResponse updateCourse(Integer courseId, CourseRequest request) {
        var existingCourse = repository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Course not found with ID: " + courseId));

        existingCourse.setName(request.getName());
        existingCourse.setCode(request.getCode());
        existingCourse.setDescription(request.getDescription());
        existingCourse.setCredits(request.getCredits());
        existingCourse.setSchoolId(request.getSchoolId());

        var updatedCourse = repository.save(existingCourse);
        return mapToResponse(updatedCourse);
    }

    public void deleteCourse(Integer courseId) {
        if (!repository.existsById(courseId)) {
            throw new EntityNotFoundException(
                    "Course not found with ID: " + courseId);
        }
        repository.deleteById(courseId);
    }

    private CourseResponse mapToResponse(Course course) {
        return CourseResponse.builder()
                .id(course.getId())
                .name(course.getName())
                .code(course.getCode())
                .description(course.getDescription())
                .credits(course.getCredits())
                .schoolId(course.getSchoolId())
                .build();
    }
}
