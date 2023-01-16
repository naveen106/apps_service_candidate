package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "onboarding_candidate")

public class OnboardingCandidate {
    @Id private String id;
    @Indexed private String firstName;
    @Indexed private String lastName;
    private String candidateId;
    private String requirementId;
    private String onboardingEmailStatus;
    private String documentUploadStatus;
    private String offerLetterStatus;
    private String offerAcceptedStatus;
    private String BGC;
    private String visaApplicationStatus;
    private String visaApprovedStatus;
    private String documentStampingStatus;
    private String dateOfTravellingStatus;
    private String joiningStatus;
    private Object onboardingStatus;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;
    //private boolean deleted = Boolean.FALSE;

}
