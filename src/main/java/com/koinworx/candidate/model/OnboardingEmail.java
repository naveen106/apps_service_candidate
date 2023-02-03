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
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Date onboardingDate;
    private Integer updatedBy;
    private Boolean deleted=false;

}
