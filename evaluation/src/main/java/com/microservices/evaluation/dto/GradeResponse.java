package com.microservices.evaluation.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GradeResponse {
    private Integer id;
    private Integer studentId;
    private Integer examId;
    private Integer courseId;
    private Integer schoolId;
    private Double score;
    private Double maxScore;
    private Double percentage;
    private String grade;
    private String remarks;
    private LocalDateTime gradedDate;
}
