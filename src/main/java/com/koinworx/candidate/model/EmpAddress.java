package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import javax.validation.constraints.Pattern;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "empAddress")
public class EmpAddress {
    @Id
    private String id;
    private String effectiveDate;
    private String addressLine1;
    private String addressLine2;
    private String city;
    private String state;
    private String phone;
    @DBRef
    private EmployeeDetails employeeDetails;
    @Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",

            flags = Pattern.Flag.CASE_INSENSITIVE)
    private String email;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private String flag="0";
    private Boolean deleted = false;

}
