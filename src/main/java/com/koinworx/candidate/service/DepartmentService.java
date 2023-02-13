package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Department;

public interface DepartmentService {
Department addDepartment(Department department);
void deleteDepartment(String id);
Department updateDepartment(Department department);
}
