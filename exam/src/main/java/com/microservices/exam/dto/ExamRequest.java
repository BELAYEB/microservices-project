package com.microservices.exam.dto;

import com.microservices.exam.entity.ExamStatus;
import com.microservices.exam.entity.ExamType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExamRequest {
    @NotBlank(message = "Title is required")
    @Size(max = 200, message = "Title cannot exceed 200 characters")
    private String title;

    @NotBlank(message = "Description is required")
    @Size(max = 2000, message = "Description cannot exceed 2000 characters")
    private String description;

    @NotNull(message = "Exam type is required")
    private ExamType type;

    @NotNull(message = "Exam date is required")
    @Future(message = "Exam date must be in the future")
    private LocalDateTime examDate;

    @NotNull(message = "Duration is required")
    @Min(value = 1, message = "Duration must be at least 1 minute")
    private Integer durationMinutes;

    @NotNull(message = "Max score is required")
    @DecimalMin(value = "0.1", inclusive = true, message = "Max score must be greater than zero")
    private Double maxScore;

    @NotNull(message = "Course ID is required")
    private Integer courseId;

    @NotNull(message = "School ID is required")
    private Integer schoolId;

    @NotNull(message = "Exam status is required")
    private ExamStatus status;
}
