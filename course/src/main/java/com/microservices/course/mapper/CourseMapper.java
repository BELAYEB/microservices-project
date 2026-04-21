package com.microservices.course.mapper;

import com.microservices.course.dto.CourseRequest;
import com.microservices.course.dto.CourseResponse;
import com.microservices.course.entity.Course;
import org.springframework.stereotype.Component;

/**
 * Maps between Course entity and DTOs.
 * SRP: Service handles business logic, mapper handles data transformation.
 */
@Component
public class CourseMapper {

    public Course toEntity(CourseRequest request) {
        return Course.builder()
                .name(request.getName())
                .code(request.getCode())
                .description(request.getDescription())
                .credits(request.getCredits())
                .schoolId(request.getSchoolId())
                .build();
    }

    public CourseResponse toResponse(Course course) {
        return CourseResponse.builder()
                .id(course.getId())
                .name(course.getName())
                .code(course.getCode())
                .description(course.getDescription())
                .credits(course.getCredits())
                .schoolId(course.getSchoolId())
                .build();
    }

    public void updateEntityFromRequest(CourseRequest request, Course course) {
        course.setName(request.getName());
        course.setCode(request.getCode());
        course.setDescription(request.getDescription());
        course.setCredits(request.getCredits());
        course.setSchoolId(request.getSchoolId());
    }
}
