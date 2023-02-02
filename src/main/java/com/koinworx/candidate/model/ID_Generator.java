package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.FieldNameConstants;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
@FieldNameConstants
@Document("id_sequence")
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
