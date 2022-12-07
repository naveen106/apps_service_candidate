package com.koinworx.candidate.model;

import java.util.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "onboarding_candidate_details")

public class CandidateOnboarding {
  @Id private String referenceId;
  private String firstName;
  private String lastName;
  private long phone;
  @Email
  private String email;
  private String document;
  
  private ArrayList<String> expCertificates;
  private ArrayList<String> eduCertificates;
  
  @DBRef
  private ArrayList<COExperience> expList;
  
  @DBRef
  private ArrayList<COEducation> eduList;
  
  private Boolean submitted = false;   //submitted(true) or saved(false)
  
}

