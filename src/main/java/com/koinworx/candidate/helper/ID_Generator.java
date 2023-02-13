package com.koinworx.candidate.helper;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.annotation.Id;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldNameConstants
public class ID_Generator {
  @Id
  private String id;
  private String fieldName;
  private String description;
  private String idPrefix;
  private Long currentNum;
  private LocalDate createdDate;
  private Integer createdBy;
  private LocalDate updatedDate;
  private Integer updatedBy;
  private Boolean deleted = false;
}
