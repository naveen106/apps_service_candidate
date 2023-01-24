package com.koinworx.candidate.service;

import com.koinworx.candidate.model.OnboardingEmail;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.servlet.http.PushBuilder;
import java.util.List;

@Service
public interface OnboardingEmailService{

    void sendEmail(String to,String cc,String bcc,String subject, String bodyText,String link) throws MessagingException;
    public OnboardingEmail saveEmail(OnboardingEmail onboardingEmail);
    public long getOnboardingEmailSequenceNo();
    public List<OnboardingEmail> getListOnboardingEmail();
    public OnboardingEmail getOnboardingEmailById(String id);
    public void updateOnboardingEmail(OnboardingEmail onboardingEmail);
    public void deleteOnboardingEmail(OnboardingEmail onboardingEmail);
}
