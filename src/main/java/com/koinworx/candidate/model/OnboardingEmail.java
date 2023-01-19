package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import java.util.Date;

@Document(collection = "Onboarding_bgcEmail")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnboardingEmail{
    @Id
    private String id;
    @Email
    @NotNull(message = "You need to enter email in to")
    private String to;
    @Email
    private String cc;
    @Email
    private String bcc;
    private String subject;
    private String bodyText;
    private String link;
    private String requirementId;
    private String candidateId;
    private String firstName;
    private String lastName;
    private String onboardingEmailSent;
    private String documentUploadedBy;
    private String offerLetterSent;
    private String offerLetterStatus;
    private String BGC;
    private String visaApplicationSent;
    private String visaApplicationApproved;
    private String visaStampingDone;
    private String travelDateConfirmed;
    private String joined;
    private String onboardingStatus;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted=false;

}

