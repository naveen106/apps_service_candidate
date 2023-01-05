package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.repository.OnboardingEmailRepository;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;

@Service
public class OnboardingEmailServiceImpl implements OnboardingEmailService{

    @Autowired
    private OnboardingEmailRepository Emailrepository;
    private JavaMailSender mailSender;

    public OnboardingEmailServiceImpl(JavaMailSender mailSender){
        this.mailSender=mailSender;
    }
    @Override
    public void sendEmail(String To,String Cc,String Bcc,String Subject,String BodyText,String Link) throws MailException {
        SimpleMailMessage simpleMailMessage=new SimpleMailMessage();
        simpleMailMessage.setFrom("koinworxbv@gmail.com");
        simpleMailMessage.setTo(To);
        if(Cc!=null) {
            simpleMailMessage.setCc(Cc);
        }
        if(Bcc!=null) {
            simpleMailMessage.setBcc(Bcc);
        }
        simpleMailMessage.setSubject(Subject);
        simpleMailMessage.setText(BodyText);
        simpleMailMessage.setReplyTo(Link);

        this.mailSender.send(simpleMailMessage);

    }
    @Override
    public OnboardingEmail saveEmail(OnboardingEmail onboardingEmail1)
    {
        return Emailrepository.save(onboardingEmail1);
    }

}
