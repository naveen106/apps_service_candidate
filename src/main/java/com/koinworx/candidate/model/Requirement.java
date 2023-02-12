package com.koinworx.candidate.model;

import com.koinworx.candidate.helper.DropDown;
import com.koinworx.candidate.helper.LoadFile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class Requirement {
    private String id;
    private String requirementName;
    private String description;
    private String date;
    private DropDown requirementType;
    private String client;
    private String endClient;
    private String clientSideOwner;
    private List<DropDown> skillSet;
    private Integer noOfExperience;
    private DropDown country;
    private String city;
    private Integer noOfPosition;
    private String budget;
    private DropDown currency;
    private DropDown severity;
    private DropDown status;
    private String owner;
    private LoadFile jobDescription;
    private LocalDate createdDate;
    private Integer createdBy;
    private String updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;
}
