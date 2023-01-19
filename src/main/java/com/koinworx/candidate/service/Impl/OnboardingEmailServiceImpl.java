package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.OnboardingEmail;
import com.koinworx.candidate.model.SequenceGenerator;
import com.koinworx.candidate.repository.OnboardingEmailRepository;
import com.koinworx.candidate.service.OnboardingEmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.FindAndModifyOptions;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.util.Objects;


@Service
public class OnboardingEmailServiceImpl implements OnboardingEmailService{

    @Autowired
    private MongoOperations mongoOperations;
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
        long lastSeqNumber = getOnboardingEmailSequenceNo();
        String id =  Constants.onboardingEmailSeqName + lastSeqNumber;  //prefix + sequenceNumber
        onboardingEmail1.setId(id);
        return Emailrepository.save(onboardingEmail1);
    }
    @Override
    public long getOnboardingEmailSequenceNo() {

        final long increaseBy = 1;

        Query query = new Query(Criteria.where("onboardingEmailSeqName").is(Constants.onboardingEmailSeqName));
        Update update = new Update().inc("onboardingEmailSeqNum", increaseBy);

        FindAndModifyOptions options  = new FindAndModifyOptions();
        options.returnNew(true);
        options.upsert(true);

        SequenceGenerator count = mongoOperations.findAndModify(query, update, options, SequenceGenerator.class);

        return !Objects.isNull(count)? count.getOnboardingEmailSeqNum() : increaseBy;

    }

}
