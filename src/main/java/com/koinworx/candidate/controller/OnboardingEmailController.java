package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.mail.MessagingException;
import javax.validation.Valid;

@RestController
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
public class OnboardingEmailController {

      private final OnboardingEmailService onboardingEmailService;

      public OnboardingEmailController(@RequestBody @Valid OnboardingEmailService onboardingEmailService){
            this.onboardingEmailService=onboardingEmailService;
      }
      @PostMapping("candidate/sendmail")
      public ResponseEntity<String> sendEmail(@RequestBody @Valid OnboardingEmail onboardingemail) throws MessagingException
      {
               this.onboardingEmailService.sendEmail(onboardingemail.getTo(),onboardingemail.getCc(),onboardingemail.getBcc(),onboardingemail.getSubject(),onboardingemail.getBodyText(), onboardingemail.getLink());
               this.onboardingEmailService.saveEmail(onboardingemail);
               return ResponseEntity.ok("mail has been sent successfully");

      }

}
