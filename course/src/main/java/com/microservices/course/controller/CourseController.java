package com.microservices.course.controller;

import com.microservices.course.dto.CourseRequest;
import com.microservices.course.dto.CourseResponse;
import com.microservices.course.service.ICourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final ICourseService service;

    @PostMapping
    public ResponseEntity<CourseResponse> saveCourse(@RequestBody @Valid CourseRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveCourse(request));
    }

    @GetMapping
    public ResponseEntity<List<CourseResponse>> findAllCourses() {
        return ResponseEntity.ok(service.findAllCourses());
    }

    @GetMapping("/{course-id}")
    public ResponseEntity<CourseResponse> findCourseById(@PathVariable("course-id") Integer courseId) {
        return ResponseEntity.ok(service.findCourseById(courseId));
    }

    @GetMapping("/school/{school-id}")
    public ResponseEntity<List<CourseResponse>> findCoursesBySchoolId(@PathVariable("school-id") Integer schoolId) {
        return ResponseEntity.ok(service.findCoursesBySchoolId(schoolId));
    }

    @PutMapping("/{course-id}")
    public ResponseEntity<CourseResponse> updateCourse(@PathVariable("course-id") Integer courseId, @RequestBody @Valid CourseRequest request) {
        return ResponseEntity.ok(service.updateCourse(courseId, request));
    }

    @DeleteMapping("/{course-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable("course-id") Integer courseId) {
        service.deleteCourse(courseId);
    }
}
