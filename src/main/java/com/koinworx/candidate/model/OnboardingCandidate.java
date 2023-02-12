package com.koinworx.candidate.model;

import com.koinworx.candidate.helper.DropDown;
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
    @Indexed
    private String firstName;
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
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private boolean deleted = false;
}
