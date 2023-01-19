package com.koinworx.candidate.service;

import com.koinworx.candidate.model.OnboardingEmail;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;

@Service
public interface OnboardingEmailService{

    void sendEmail(String to,String cc,String bcc,String subject, String bodyText,String link) throws MessagingException;
    public OnboardingEmail saveEmail(OnboardingEmail onboardingEmail);
    public long getOnboardingEmailSequenceNo();
}
