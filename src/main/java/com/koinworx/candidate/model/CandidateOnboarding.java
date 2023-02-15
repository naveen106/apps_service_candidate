package com.koinworx.candidate.model;

import com.koinworx.candidate.helper.LoadFile;
import com.koinworx.candidate.helper.Referances;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "candidate_onboarding")

public class CandidateOnboarding {
  @Id private String id;
  private String candidateId;
  private String firstName;
  private String lastName;
  private long phone;
  @Email
  private String email;
  private ArrayList<LoadFile> documents;
  private ArrayList<LoadFile> expCertificates;
  private ArrayList<LoadFile> eduCertificates;
  private  ArrayList<LoadFile> identityProofs;
  private ArrayList<Referances> references;
  @DBRef  private ArrayList<COExperience> expList;
  @DBRef  private ArrayList<COEducation> eduList;
//  private ArrayList<Reference> references;
  private Boolean submitted = false;   //submitted(true) or saved(false)
  private String createdDate;
  private Integer createdBy;
  private String updatedDate;
  private Integer updatedBy;
  private Boolean deleted = false;
}

