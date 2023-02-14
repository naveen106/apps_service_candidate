package com.koinworx.candidate.service;

import com.koinworx.candidate.model.EmploymentStatus;

public interface EmploymentStatusService {
    EmploymentStatus addEmploymentStatus(EmploymentStatus employmentStatus);

    void deleteEmploymentStatus(String id);

    EmploymentStatus updateEmploymentStatus(EmploymentStatus employmentStatus);
}
