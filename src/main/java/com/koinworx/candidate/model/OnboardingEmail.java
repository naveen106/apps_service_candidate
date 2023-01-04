package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

@Document(collection = "onboradingemail")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OnboardingEmail{
    @Email
    @NotNull(message = "You need to enter email in to")
    private String to;

    private String subject;
    private String bodyText;
    private String link;

}

