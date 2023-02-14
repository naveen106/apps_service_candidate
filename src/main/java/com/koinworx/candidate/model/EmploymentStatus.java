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
@FieldNameConstants
@Data
@Document(collection = "employmentStatus")
public class EmploymentStatus {
    @Id
    private String id;
    private String value;
    private String desc;
    private LocalDate createdDate;
    private Integer createdBy;
    private LocalDate updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;

}
