package com.koinworx.candidate.service;

import com.koinworx.candidate.model.EmploymentStatus;
import com.koinworx.candidate.model.EmploymentType;

public interface EmploymentTypeService {
    EmploymentType addEmploymentType(EmploymentType employmentType);

    void deleteEmploymentType(String id);

    EmploymentType updateEmploymentType(EmploymentType employmentType);
}
