package com.microservices.evaluation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class StudentReportCard {
    private Integer studentId;
    private String studentName;
    private Double gpa;
    private String overallGrade;
    private List<GradeResponse> grades;
}
