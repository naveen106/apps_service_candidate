package com.koinworx.candidate.model;

import com.koinworx.candidate.helper.DropDown;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;


@Document(collection = "professional_details")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class EmpProfessionalDetails {
    @Id
    private String id;
    private String effectiveDate;
    @DBRef
    private Department department;
    @DBRef
    private Designation designation;
    private String salary;
    private DropDown currency;
    private DropDown country;
    private String city;
    private String reportTo;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;

}
