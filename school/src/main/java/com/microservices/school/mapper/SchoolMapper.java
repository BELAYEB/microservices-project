package com.microservices.school.mapper;

import com.microservices.school.dto.SchoolRequest;
import com.microservices.school.dto.SchoolResponse;
import com.microservices.school.entity.School;
import org.springframework.stereotype.Component;

/**
 * Maps between School entity and DTOs.
 * SRP: Service handles business logic, mapper handles data transformation.
 */
@Component
public class SchoolMapper {

    public School toEntity(SchoolRequest request) {
        return School.builder()
                .name(request.getName())
                .email(request.getEmail())
                .build();
    }

    public SchoolResponse toResponse(School school) {
        return SchoolResponse.builder()
                .id(school.getId())
                .name(school.getName())
                .email(school.getEmail())
                .build();
    }

    public void updateEntityFromRequest(SchoolRequest request, School school) {
        school.setName(request.getName());
        school.setEmail(request.getEmail());
    }
}
