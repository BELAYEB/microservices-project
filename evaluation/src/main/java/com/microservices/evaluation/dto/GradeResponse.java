package com.microservices.evaluation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GradeResponse {
    private Integer examId;
    private String examTitle;
    private Double score;
    private Double maxScore;
    private Double percentage;
    private String grade;
    private String remarks;
}
