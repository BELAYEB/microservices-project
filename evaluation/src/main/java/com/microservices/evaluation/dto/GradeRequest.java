package com.microservices.evaluation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GradeRequest {
    private Integer studentId;
    private Integer examId;
    private Integer courseId;
    private Integer schoolId;
    private Double score;
    private Double maxScore;
    private String remarks;
}
