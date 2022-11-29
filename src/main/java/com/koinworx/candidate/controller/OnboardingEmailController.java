package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
public class OnboardingEmailController {

      private final OnboardingEmailService onboardingEmailService;

      public OnboardingEmailController(OnboardingEmailService onboardingEmailService){
            this.onboardingEmailService=onboardingEmailService;
      }
      @PostMapping("candidate/sendmail")
      public ResponseEntity<String> sendEmail(@Valid @RequestBody OnboardingEmail onboardingemail)
      {
               this.onboardingEmailService.sendEmail(onboardingemail.getTo(),onboardingemail.getCc(),onboardingemail.getBcc(),onboardingemail.getSubject(),onboardingemail.getBodyText(), onboardingemail.getLink());
               this.onboardingEmailService.saveEmail(onboardingemail);
               return ResponseEntity.ok("mail has been sent successfully");

      }

}
