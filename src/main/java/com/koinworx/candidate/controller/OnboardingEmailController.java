package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
public class OnboardingEmailController {

      private final OnboardingEmailService onboardingEmailService;

      public OnboardingEmailController(@RequestBody @Valid OnboardingEmailService onboardingEmailService){
            this.onboardingEmailService=onboardingEmailService;
      }
      @CrossOrigin(origins = "http://localhost:3000")
      @PostMapping("candidate/sendmail")
      public ResponseEntity<String> sendEmail(@RequestBody @Valid OnboardingEmail onboardingemail)
      {
               this.onboardingEmailService.sendEmail(onboardingemail.getTo(),onboardingemail.getCc(),onboardingemail.getBcc(),onboardingemail.getSubject(),onboardingemail.getBodyText(), onboardingemail.getLink());
               this.onboardingEmailService.saveEmail(onboardingemail);
               return ResponseEntity.ok("mail has been sent successfully");

      }

}
