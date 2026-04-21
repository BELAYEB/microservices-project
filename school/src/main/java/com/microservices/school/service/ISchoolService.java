package com.microservices.school.service;

import com.microservices.school.dto.FullSchoolResponse;
import com.microservices.school.dto.SchoolRequest;
import com.microservices.school.dto.SchoolResponse;

import java.util.List;

/**
 * Service interface for School operations.
 * DIP: Controllers depend on this abstraction, not concrete implementations.
 */
public interface ISchoolService {

    SchoolResponse saveSchool(SchoolRequest request);

    List<SchoolResponse> findAllSchools();

    SchoolResponse findSchoolById(Integer schoolId);

    FullSchoolResponse findSchoolWithStudents(Integer schoolId);

    SchoolResponse updateSchool(Integer schoolId, SchoolRequest request);

    void deleteSchool(Integer schoolId);
}
