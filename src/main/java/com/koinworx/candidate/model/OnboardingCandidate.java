package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "onboarding_candidate")

public class OnboardingCandidate {
    @Id private String id;
    @Indexed private String firstName;
    @Indexed private String lastName;
    private String phone;
    @Email
    private String email;
    private String candidateId;
    private String requirementId;
    private DropDown candidateStatus;
    private DropDown onboardingEmailStatus;
    private DropDown documentUploadStatus;
    private DropDown offerLetterStatus;
    private DropDown offerAcceptedStatus;
    private String BGC;
    private DropDown visaApplicationStatus;
    private DropDown visaApprovedStatus;
    private DropDown documentStampingStatus;
    private DropDown dateOfTravellingStatus;
    private DropDown joiningStatus;
    private DropDown onboardingStatus;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;
    //private boolean deleted = Boolean.FALSE;

}
