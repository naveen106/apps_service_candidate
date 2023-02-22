package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.NotNull;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
@Document(collection = "employee")
public class Employee {
    @Id
    private String id;
    @NotNull(message = "Employee first name should not be null")
    private String firstName;
    private String lastName;
    private String joiningDate;
    @DBRef
    private EmploymentStatus status;
    @DBRef
    private EmploymentType employmentType;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;
}
