package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SequenceGenerator {
  
  public long candidateSeqNum; //count or suffix
  public long candidateRequirementSeqNum;
}
