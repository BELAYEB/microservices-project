package com.microservices.evaluation.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GradeRequest {
    @NotNull(message = "Student ID is required")
    private Integer studentId;

    @NotNull(message = "Exam ID is required")
    private Integer examId;

    @NotNull(message = "Course ID is required")
    private Integer courseId;

    @NotNull(message = "School ID is required")
    private Integer schoolId;

    @NotNull(message = "Score is required")
    @DecimalMin(value = "0.0", inclusive = true, message = "Score cannot be negative")
    private Double score;

    @NotNull(message = "Max score is required")
    @DecimalMin(value = "0.1", inclusive = true, message = "Max score must be greater than zero")
    private Double maxScore;

    @NotBlank(message = "Remarks are required")
    @Size(max = 500, message = "Remarks cannot exceed 500 characters")
    private String remarks;
}
