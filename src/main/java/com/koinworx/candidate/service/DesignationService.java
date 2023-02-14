package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Designation;

public interface DesignationService {
Designation addDesignation(Designation designation);
void deleteDesignation(String id);
Designation updateDesignation(Designation designation);
}
