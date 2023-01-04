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

//    public OnboardingEmail(){
//
//    }
//
//    public OnboardingEmail(String to, String cc, String bcc, String subject, String bodyText, String link) {
//        this.to = to;
//        this.cc = cc;
//        this.bcc = bcc;
//        this.subject = subject;
//        this.bodyText = bodyText;
//        this.link = link;
//    }
//
//    public String getTo() {
//        return to;
//    }
//
//    public void setTo(String to) {
//        this.to = to;
//    }
//
//    public String getCc() {
//        return cc;
//    }
//
//    public void setCc(String cc) {
//        this.cc = cc;
//    }
//
//    public String getBcc() {
//        return bcc;
//    }
//
//    public void setBcc(String bcc) {
//        this.bcc = bcc;
//    }
//
//    public String getSubject() {
//        return subject;
//    }
//
//    public void setSubject(String subject) {
//        this.subject = subject;
//    }
//
//    public String getBodyText() {
//        return bodyText;
//    }
//
//    public void setBodyText(String bodyText) {
//        this.bodyText =bodyText;
//    }
//
//    public String getLink() {
//        return link;
//    }
//
//    public void setLink(String link) {
//        this.link = link;
//    }
}

