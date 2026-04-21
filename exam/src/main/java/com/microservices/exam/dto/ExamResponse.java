package com.microservices.exam.dto;

import com.microservices.exam.entity.ExamStatus;
import com.microservices.exam.entity.ExamType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ExamResponse {
    private Integer id;
    private String title;
    private String description;
    private ExamType type;
    private LocalDateTime examDate;
    private Integer durationMinutes;
    private Double maxScore;
    private Integer courseId;
    private Integer schoolId;
    private ExamStatus status;
}
