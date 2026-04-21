package com.microservices.evaluation.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "grades")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false)
    private Integer studentId;
    
    @Column(nullable = false)
    private Integer examId;
    
    private Integer courseId;
    
    private Integer schoolId;
    
    @Column(nullable = false)
    private Double score;
    
    @Column(nullable = false)
    private Double maxScore;
    
    private Double percentage;
    
    private String grade;
    
    private String remarks;
    
    @Column(nullable = false)
    private LocalDateTime gradedDate;
}
