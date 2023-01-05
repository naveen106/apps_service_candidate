package com.koinworx.candidate.service;

import com.koinworx.candidate.model.OnboardingEmail;
import org.springframework.stereotype.Service;

@Service
public interface OnboardingEmailService{

    void sendEmail(String to,String cc,String bcc,String subject, String bodyText,String link);
    public OnboardingEmail saveEmail(OnboardingEmail onboardingEmail);
}
