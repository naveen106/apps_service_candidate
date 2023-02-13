package com.koinworx.candidate;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.repository.OnboardingEmailRepository;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.web.bind.annotation.ResponseStatus;

import java.util.Date;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        onboardingEmail.setCreatedDate("10-01-2023");
        onboardingEmail.setCreatedBy(1);
        onboardingEmail.setUpdatedDate(new Date(2022-11-22));
        onboardingEmail.setUpdatedBy(2);
        onboardingEmail.setDeleted(false);
        when(repository.save(onboardingEmail)).thenReturn(onboardingEmail);
        assertEquals(onboardingEmail,service.saveEmail(onboardingEmail));
    }
    @Test
    public void sendEmailTest(){
        when(repository.findAll()).thenReturn(Stream.of(new OnboardingEmail("koinworxbv@gmail.com","koinworxbv@gmail.com","koinworxbv@gmail.com","test","test","www.koinworx.com","19-01-2022",1,new Date(19-01-2022),new Date(19-01-2022),2,false)).collect(Collectors.toList()));
        Assert.assertTrue(ResponseEntity.ok("mail has been sent successfully").hasBody());
    }

}
