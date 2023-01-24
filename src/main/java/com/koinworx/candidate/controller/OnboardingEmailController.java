package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.CrossOrigin;

import javax.mail.MessagingException;
import javax.validation.Valid;
import java.util.List;

@RestController
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RequestMapping("/onboardingEmail")
public class OnboardingEmailController {

      private final OnboardingEmailService onboardingEmailService;

      public OnboardingEmailController(@RequestBody @Valid OnboardingEmailService onboardingEmailService){
            this.onboardingEmailService=onboardingEmailService;
      }
      @PostMapping("/sendmail")
      public ResponseEntity<String> sendEmail(@RequestBody @Valid OnboardingEmail onboardingemail) throws MessagingException
      {
               this.onboardingEmailService.sendEmail(onboardingemail.getTo(),onboardingemail.getCc(),onboardingemail.getBcc(),onboardingemail.getSubject(),onboardingemail.getBodyText(), onboardingemail.getLink());
               this.onboardingEmailService.saveEmail(onboardingemail);
               return ResponseEntity.ok("mail has been sent successfully");

      }
      @GetMapping("/list")
        public List<OnboardingEmail> getListOnboardingEmail(){
                return onboardingEmailService.getListOnboardingEmail();
      }
      @GetMapping("/{id}")
      public OnboardingEmail getOnboardingEmailById(@PathVariable("id") String id){
       return onboardingEmailService.getOnboardingEmailById(id);}

    @PutMapping("/update")
    @ResponseBody
    public String updateOnboardingEmail(@RequestBody OnboardingEmail onboardingEmail){
        if(onboardingEmail == null)
            return "onboardingEmail can't be null";
        if(onboardingEmail.getId()==null)
            return "OnboardingEmail id can't be null";
        onboardingEmailService.updateOnboardingEmail(onboardingEmail);
        return "OnboardingEmail updated successfully";
    }
    @DeleteMapping("/delete")
    @ResponseBody
    public String deleteOnboardingEmail(@RequestBody OnboardingEmail onboardingEmail){
        if(onboardingEmail == null)
            return "onboardingEmail can't be null";
        if(onboardingEmail.getId()==null)
            return "OnboardingEmail id can't be null";
        onboardingEmailService.deleteOnboardingEmail(onboardingEmail);
        return "Onboarding Email removed successfully";
    }


}
