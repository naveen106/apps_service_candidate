package com.koinworx.candidate.service.Impl;

import com.koinworx.candidate.model.Constants;
import com.koinworx.candidate.model.OnboardingCandidate;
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
import javax.swing.text.html.Option;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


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
//        String id =  Constants.onboardingEmailSeqName + lastSeqNumber;  //prefix + sequenceNumber
//        onboardingEmail1.setId(id);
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
    @Override
    public List<OnboardingEmail> getListOnboardingEmail(){
       Query query= new Query(Criteria.where("deleted").is(false));
        List<OnboardingEmail> onboardingEmailList=mongoOperations.find(query,OnboardingEmail.class);
        return onboardingEmailList;

    }
    @Override
    public OnboardingEmail getOnboardingEmailById(String id) {
        Optional<OnboardingEmail> findById = Emailrepository.findById(id);
        if (findById.isPresent()) {
            OnboardingEmail onboardingEmailEntity = findById.get();
            if (onboardingEmailEntity.getDeleted() == false)
                return onboardingEmailEntity;
        }
        return  null;
    }
    @Override
   public void updateOnboardingEmail(OnboardingEmail onboardingEmail)
    {
        Query query=new Query(Criteria.where("id").is(onboardingEmail.getId()));
        OnboardingEmail onboardingEmail1=mongoOperations.findOne(query,OnboardingEmail.class);
        if(onboardingEmail1!=null)
        {
            Emailrepository.save(onboardingEmail);
        }
    }
    @Override
    public void deleteOnboardingEmail(OnboardingEmail onboardingEmail)
    {
        Query query=new Query(Criteria.where("id").is(onboardingEmail.getId()));
        OnboardingEmail onboardingEmail1=mongoOperations.findOne(query,OnboardingEmail.class);
        if(onboardingEmail1!=null)
        {
            onboardingEmail1.setDeleted(true);
            Emailrepository.save(onboardingEmail1);
        }
    }


}
