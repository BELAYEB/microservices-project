package com.microservices.school.controller;

import com.microservices.school.dto.FullSchoolResponse;
import com.microservices.school.dto.SchoolRequest;
import com.microservices.school.dto.SchoolResponse;
import com.microservices.school.service.ISchoolService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/schools")
@RequiredArgsConstructor
public class SchoolController{
    private final ISchoolService service;

    @PostMapping
    public ResponseEntity<SchoolResponse> save(@RequestBody @Valid SchoolRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(service.saveSchool(request));
    }

    @GetMapping
    public ResponseEntity<List<SchoolResponse>> findAllSchools(){
        return ResponseEntity.ok(service.findAllSchools());
    }

    @GetMapping("/{school-id}")
    public ResponseEntity<SchoolResponse> findSchoolById(@PathVariable("school-id") Integer schoolId){
        return ResponseEntity.ok(service.findSchoolById(schoolId));
    }

    @GetMapping("/with-students/{school-id}")
    public ResponseEntity<FullSchoolResponse> findSchoolWithStudents(@PathVariable("school-id") Integer schoolId){
        return ResponseEntity.ok(service.findSchoolWithStudents(schoolId));
    }

    @PutMapping("/{school-id}")
    public ResponseEntity<SchoolResponse> update(@PathVariable("school-id") Integer schoolId, @RequestBody @Valid SchoolRequest request){
        return ResponseEntity.ok(service.updateSchool(schoolId, request));
    }

    @DeleteMapping("/{school-id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable("school-id") Integer schoolId){
        service.deleteSchool(schoolId);
    }
}
