package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("Reference")
public class Reference {
  @Id
  private String id;
  private String refCompany;
  private String refName;
  private Long refPhone;
  private String refDesignation;
  private Integer createdBy;
  private LocalDate updatedDate;
  private Integer updatedBy;
  private Boolean deleted = false;
}

