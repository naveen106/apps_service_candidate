package com.koinworx.candidate.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class CandidateStatus{
  private String id;
  private String value;
  private LocalDate createdDate;
  private Integer createdBy;
  private LocalDate updatedDate;
  private Integer updatedBy;
  private Boolean deleted = false;
}