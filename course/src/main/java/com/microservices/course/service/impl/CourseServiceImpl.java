package com.microservices.course.service.impl;

import com.microservices.course.dto.CourseRequest;
import com.microservices.course.dto.CourseResponse;
import com.microservices.course.mapper.CourseMapper;
import com.microservices.course.repository.CourseRepository;
import com.microservices.course.service.ICourseService;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements ICourseService {

    private final CourseRepository repository;
    private final CourseMapper mapper;

    @Override
    public CourseResponse saveCourse(CourseRequest request) {
        if (repository.existsByCode(request.getCode())) {
            throw new IllegalArgumentException("Course code already exists: " + request.getCode());
        }
        var course = mapper.toEntity(request);
        var savedCourse = repository.save(course);
        return mapper.toResponse(savedCourse);
    }

    @Override
    public List<CourseResponse> findAllCourses() {
        return repository.findAll().stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponse findCourseById(Integer courseId) {
        return repository.findById(courseId)
                .map(mapper::toResponse)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Course not found with ID: " + courseId));
    }

    @Override
    public List<CourseResponse> findCoursesBySchoolId(Integer schoolId) {
        return repository.findBySchoolId(schoolId).stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponse updateCourse(Integer courseId, CourseRequest request) {
        var existingCourse = repository.findById(courseId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "Course not found with ID: " + courseId));

        mapper.updateEntityFromRequest(request, existingCourse);

        var updatedCourse = repository.save(existingCourse);
        return mapper.toResponse(updatedCourse);
    }

    @Override
    public void deleteCourse(Integer courseId) {
        if (!repository.existsById(courseId)) {
            throw new EntityNotFoundException(
                    "Course not found with ID: " + courseId);
        }
        repository.deleteById(courseId);
    }
}
