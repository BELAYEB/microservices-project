package com.microservices.school.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class FullSchoolResponse {
    private Integer id;
    private String name;
    private String email;
    private List<StudentResponse> students;
}
