package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.DBRef;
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
    private DropDown onboardingEmailSent; //yes/no
    private String documentUploadedBy;
    private DropDown offerLetterStatus; //sent, accepted
    private String BGC;
    private DropDown visaApplicationSent;   //yes/no
    private DropDown visaApplicationApproved;  //yes/no
    private DropDown visaStampingDone;  //yes/no
    private DropDown travelDateConfirmed;  //yes/no
    private DropDown joined; //yes/no
    private DropDown onboardingStatus; //in-progress, completed
    private String createdDate;
    @CreatedBy
    private Integer createdBy;
    @LastModifiedDate
    private Date updatedDate;
    @LastModifiedBy
    private Integer updatedBy;
    private Boolean deleted = false;
    //private boolean deleted = Boolean.FALSE;

}
