package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;


@AllArgsConstructor
@NoArgsConstructor
@Data
public class Requirement {
  private String id;
  private String requirementName;
  private String description;
  private String date;
  private String requirementType;
  private String client;
  private String endClient;
  private String clientSideOwner;
  private ArrayList<String> skillSet;
  private Integer noOfExperience;
  private String country;
  private String city;
  private Integer noOfPosition;
  private String budget;
  private String currency;
  private String serverity;
  private String status;
  private String owner;
  private LocalDate createdDate;
  private Integer createdBy;
  private String updatedDate;
  private Integer updatedBy;
  private Boolean deleted;
}
