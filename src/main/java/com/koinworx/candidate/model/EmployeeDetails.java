package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.*;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "employeeDetails")
public class EmployeeDetails {
    @Id
    private String id;
    private String employeeId;
    private String effectiveDate;
    private String firstName;
    private String lastName;
    private String joiningDate;
    private EmploymentStatus status;
    private EmploymentType employmentType;
    private List<EmpAddress> empAddress;
    private List<EmpEmergencyContact> empEmergencyContact;
    private List<EmpProfessionalDetails> empProfessionalDetails;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;

}
