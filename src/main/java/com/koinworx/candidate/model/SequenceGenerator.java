package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;

@Data
@AllArgsConstructor
@NoArgsConstructor
@FieldNameConstants
public class SequenceGenerator {
  
  public long candidateSeqNum; //count or suffix
  public long candidateOnboardingSeqNum;
  public long COExpSeqNum;
  public long COEduSeqNum;
  public long candidateRequirementSeqNum;
  public long fileCategorySeqNum;
  public long onboardingEmailSeqNum;
  public long onboardingCandidateSeqNum;
  public long interviewSeqNum;

}
