package com.koinworx.candidate.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProposeCandidate {
  @Id
  private String id;
  private String requirementId;
  private String candidateId;
  private String proposedDate;
  private String firstName;
  private String lastName;
  private Long billRate;
  private CandidateStatus candidateStatus;
  private BillUnit billUnit;
  private DropDown onboardingStatus;
  private String currency;
  private String createdDate;
  private Integer createdBy;
  private Date updatedDate;
  private Integer updatedBy;
  private Boolean deleted = false;
}