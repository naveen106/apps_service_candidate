package com.koinworx.candidate.model;

import com.koinworx.candidate.helper.LoadFile;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document("Identity")
public class Identity {
  @Id
  private String id;
  private LoadFile fileDetail;
  private LocalDate createdDate;
  private Integer createdBy;
  private LocalDate updatedDate;
  private Integer updatedBy;
  private Boolean deleted = false;
}
