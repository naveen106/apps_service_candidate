package com.koinworx.candidate;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.repository.OnboardingEmailRepository;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class OnboardingEmailTest {
    @Autowired
    private OnboardingEmailService service;
    @MockBean
    private OnboardingEmailRepository repository;

    @Test
    public void saveEmailTest(){
        OnboardingEmail onboardingEmail= new OnboardingEmail();
        onboardingEmail.setTo("test@gmail.com");
        onboardingEmail.setCc("test@gmail.com");
        onboardingEmail.setBcc("test@gmail.com");
        onboardingEmail.setSubject("welcome to koinworx");
        onboardingEmail.setLink("www.koinworx.com");

        when(repository.save(onboardingEmail)).thenReturn(onboardingEmail);
        assertEquals(onboardingEmail,service.saveEmail(onboardingEmail));
    }
    @Test
    public void sendEmailTest(){

    }


}
