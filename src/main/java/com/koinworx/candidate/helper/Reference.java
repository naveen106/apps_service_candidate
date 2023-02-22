package com.koinworx.candidate.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Reference {
  private String refCompany;
  private String refName;
  private String email;
  private Long refPhone;
  private String refDesignation;
}
