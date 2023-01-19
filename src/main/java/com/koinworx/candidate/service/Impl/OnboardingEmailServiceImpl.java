package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.repository.OnboardingEmailRepository;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;


@Service
public class OnboardingEmailServiceImpl implements OnboardingEmailService{

    @Autowired
    private OnboardingEmailRepository Emailrepository;
    private JavaMailSender mailSender;

    public OnboardingEmailServiceImpl(JavaMailSender mailSender){
        this.mailSender=mailSender;
    }
    @Override
    public void sendEmail(String To,String Cc,String Bcc,String Subject,String BodyText,String Link) throws MessagingException {
        MimeMessage message=mailSender.createMimeMessage();
        MimeMessageHelper helper=new MimeMessageHelper(message,true);
        helper.setTo(To);
        if(Cc!=null && !Cc.isEmpty()) {
            helper.setCc(Cc);
        }
        if(Bcc!=null && !Bcc.isEmpty()) {
            helper.setBcc(Bcc);
        }
        helper.setSubject(Subject);
        helper.setText(BodyText, true);
        mailSender.send(message);

    }
    @Override
    public OnboardingEmail saveEmail(OnboardingEmail onboardingEmail1)
    {
        return Emailrepository.save(onboardingEmail1);
    }

}
