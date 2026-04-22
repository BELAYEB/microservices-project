package com.microservices.evaluation.client;

import com.microservices.evaluation.dto.StudentResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "students")
public interface StudentClient {

    @GetMapping("/api/v1/students/{student-id}")
    StudentResponse findStudentById(@PathVariable("student-id") Integer studentId);
}
