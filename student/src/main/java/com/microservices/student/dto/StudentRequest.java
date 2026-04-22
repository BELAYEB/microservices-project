package com.microservices.student.dto;

import jakarta.validation.constraints.Email;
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
public class StudentRequest {
    @NotBlank(message = "Firstname is required")
    @Size(max = 100, message = "Firstname cannot exceed 100 characters")
    private String firstname;

    @NotBlank(message = "Lastname is required")
    @Size(max = 100, message = "Lastname cannot exceed 100 characters")
    private String lastname;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotNull(message = "School ID is required")
    private Integer schoolId;
}
