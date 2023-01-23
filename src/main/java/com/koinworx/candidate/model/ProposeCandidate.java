package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;

import javax.validation.constraints.NotNull;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProposeCandidate {
  @Id
  private String id;
  @NotNull(message = "Requirement Id should not be null")
  private String requirementId;
  @NotNull(message = "Candidate Id should not be null")
  private String candidateId;
  private String proposedDate;
  @NotNull(message = "firstName should not be null")
  private String firstName;
  @NotNull(message = "lastName should not be null")
  private String lastName;
  @NotNull(message = "billrate should not be null")
  private Long billRate;
  @NotNull(message = "status should not be null")
  private String status;
  @NotNull(message = "onBoardingStatus should not be null")
  private String onBoardingStatus; //initiated
  @NotNull(message = "currency should not be null")
  private String currency;
  private String createdDate;
  private Integer createdBy;
  private Date updatedDate;
  private Integer updatedBy;
  private boolean deleted = false;
}
