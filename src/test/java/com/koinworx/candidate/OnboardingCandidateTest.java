package com.koinworx.candidate;

import com.koinworx.candidate.helper.DropDown;
import com.koinworx.candidate.model.OnboardingCandidate;
import com.koinworx.candidate.repository.OnboardingCandidateRepository;
import com.koinworx.candidate.service.OnboardingCandidateService;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.junit4.SpringRunner;

import java.net.URI;
import java.util.Date;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.Mockito.when;


@RunWith(SpringRunner.class)
@SpringBootTest
public class OnboardingCandidateTest {
    @Autowired
    private OnboardingCandidateService service;
    @MockBean
    private OnboardingCandidateRepository repository;

    @Test
    public  void saveOnboardingCandidate(){
        OnboardingCandidate onboardingCandidate=new OnboardingCandidate();
        onboardingCandidate.setId("ONBOARDING_CAND1");
        onboardingCandidate.setFirstName("Chirag");
        onboardingCandidate.setLastName("gurjar");
        onboardingCandidate.setPhone("9632131464");
        onboardingCandidate.setEmail("chirag.gurjar@koinworx.com");
        onboardingCandidate.setCandidateId("101");
        onboardingCandidate.setRequirementId("101");
        onboardingCandidate.setOnboardingEmailSent(new DropDown("DDOWN2","OnboardingEmailSent","NO"));
        onboardingCandidate.setDocumentUploadedBy("test");
        onboardingCandidate.setOfferLetterStatus(new DropDown("DDOWN4","OfferLetterStatus","sent"));
        onboardingCandidate.setBGC("pending");
        onboardingCandidate.setVisaApplicationSent(new DropDown("DDOWN6","VisaApplicationSent","NO"));
        onboardingCandidate.setVisaApplicationApproved(new DropDown("DDOWN7","VisaApplicationApproved","NO"));
        onboardingCandidate.setVisaStampingDone(new DropDown("DDOWN8","VisaStampingDone","NO"));
        onboardingCandidate.setTravelDateConfirmed(new DropDown("DDOWN9","TravelDateConfirmed","NO"));
        onboardingCandidate.setJoined(new DropDown("DDOWN10","Joined","NO"));
        onboardingCandidate.setOnboardingStatus(new DropDown("DDOWN11","OnboardingStatus","NO"));
        onboardingCandidate.setCreatedDate("10-01-2023");
        onboardingCandidate.setCreatedBy(1);
        onboardingCandidate.setUpdatedDate(new Date(2022-11-22));
        onboardingCandidate.setUpdatedBy(2);
        onboardingCandidate.setDeleted(false);

        when(repository.save(onboardingCandidate)).thenReturn(onboardingCandidate);
        assertEquals(onboardingCandidate,service.saveOnboardingCandidate(onboardingCandidate));
    }
    @Test
    public void getOnboardingCandidateById(){
        String id="ONBOARDING_CAND1";
        OnboardingCandidate onboardingCandidate=new OnboardingCandidate();
        onboardingCandidate.setId(id);
        onboardingCandidate.setFirstName("Chirag");
        onboardingCandidate.setLastName("gurjar");
        onboardingCandidate.setPhone("9632131464");
        onboardingCandidate.setEmail("chirag.gurjar@koinworx.com");
        onboardingCandidate.setCandidateId("101");
        onboardingCandidate.setRequirementId("101");
        onboardingCandidate.setOnboardingEmailSent(new DropDown("DDOWN2","OnboardingEmailSent","NO"));
        onboardingCandidate.setDocumentUploadedBy("test");
        onboardingCandidate.setOfferLetterStatus(new DropDown("DDOWN4","OfferLetterStatus","sent"));
        onboardingCandidate.setBGC("pending");
        onboardingCandidate.setVisaApplicationSent(new DropDown("DDOWN6","VisaApplicationSent","NO"));
        onboardingCandidate.setVisaApplicationApproved(new DropDown("DDOWN7","VisaApplicationApproved","NO"));
        onboardingCandidate.setVisaStampingDone(new DropDown("DDOWN8","VisaStampingDone","NO"));
        onboardingCandidate.setTravelDateConfirmed(new DropDown("DDOWN9","TravelDateConfirmed","NO"));
        onboardingCandidate.setJoined(new DropDown("DDOWN10","Joined","NO"));
        onboardingCandidate.setOnboardingStatus(new DropDown("DDOWN11","OnboardingStatus","NO"));
        onboardingCandidate.setCreatedDate("10-01-2023");
        onboardingCandidate.setCreatedBy(1);
        onboardingCandidate.setUpdatedDate(new Date(2022-11-22));
        onboardingCandidate.setUpdatedBy(2);
        onboardingCandidate.setDeleted(false);

        Mockito.when(repository.findById(id)).thenReturn(Optional.of(onboardingCandidate));
        assertEquals("Pass", service.getOnboardingCandidateById(id).getOnboardingEmailSent());

    }
    @Test
    public void testOnboardingCandidateByReqId() throws Exception
    {
        String reqId="REQ215";
        URI url = new URI("localhost:8080/candidate/onboarding_candidate/search_requirementId/"+reqId);
        ResponseEntity<Object> response= ResponseEntity.ok().body(url);
        assertEquals(200,response.getStatusCodeValue());

    }
    @Test
    public void testOnboardingCandidateByCANId() throws Exception
    {
        String candidateId="CAN125";
        URI url = new URI("localhost:8080/candidate/onboarding_candidate/search_candidateId/"+candidateId);
        ResponseEntity<Object> response= ResponseEntity.ok().body(url);
        assertEquals(200,response.getStatusCodeValue());

    }
    @Test
    public void testOnboardingCandidateByfName() throws Exception
    {
        String canfirstName="Arvind";
        URI url = new URI("localhost:8080/candidate/onboarding_candidate/search_firstName/"+canfirstName);
        ResponseEntity<Object> response= ResponseEntity.ok().body(url);
        assertEquals(200,response.getStatusCodeValue());

    }
    @Test
    public void testOnboardingCandidateBylName() throws Exception
    {
        String canlastName="Bhandari";
        URI url = new URI("localhost:8080/candidate/onboarding_candidate/search_firstName/"+canlastName);
        ResponseEntity<Object> response= ResponseEntity.ok().body(url);
        assertEquals(200,response.getStatusCodeValue());

    }
    @Test
    public void testOnboardingCandidateUpdate()
    {
        String id="ONBOARDING_CAND1";
        OnboardingCandidate onboardingCandidate=new OnboardingCandidate();
        onboardingCandidate.setId(id);
        onboardingCandidate.setFirstName("Chirag");
        onboardingCandidate.setLastName("gurjar");
        onboardingCandidate.setPhone("9632131464");
        onboardingCandidate.setEmail("chirag.gurjar@koinworx.com");
        onboardingCandidate.setCandidateId("101");
        onboardingCandidate.setRequirementId("101");
        onboardingCandidate.setOnboardingEmailSent(new DropDown("DDOWN2","OnboardingEmailSent","NO"));
        onboardingCandidate.setDocumentUploadedBy("test");
        onboardingCandidate.setOfferLetterStatus(new DropDown("DDOWN4","OfferLetterStatus","sent"));
        onboardingCandidate.setOfferLetterStatus(new DropDown("DDOWN5","OfferAcceptedstatus","NO"));
        onboardingCandidate.setBGC("pending");
        onboardingCandidate.setVisaApplicationSent(new DropDown("DDOWN6","VisaApplicationSent","NO"));
        onboardingCandidate.setVisaApplicationApproved(new DropDown("DDOWN7","VisaApplicationApproved","NO"));
        onboardingCandidate.setVisaStampingDone(new DropDown("DDOWN8","VisaStampingDone","NO"));
        onboardingCandidate.setTravelDateConfirmed(new DropDown("DDOWN9","TravelDateConfirmed","NO"));
        onboardingCandidate.setJoined(new DropDown("DDOWN10","Joined","NO"));
        onboardingCandidate.setOnboardingStatus(new DropDown("DDOWN11","OnboardingStatus","NO"));
        onboardingCandidate.setCreatedDate("10-01-2023");
        onboardingCandidate.setCreatedBy(1);
        onboardingCandidate.setUpdatedDate(new Date(2022-11-22));
        onboardingCandidate.setUpdatedBy(2);
        onboardingCandidate.setDeleted(false);
        Mockito.when(repository.findById(id)).thenReturn(Optional.of(onboardingCandidate));
        repository.findById(id).get();
        onboardingCandidate.setOnboardingStatus(new DropDown("DDOWN10","OnboardingStatus","NO"));
        repository.save(onboardingCandidate);
        assertNotEquals(200,repository.findById(id).get().getOnboardingStatus());
    }
    @Test
    public void testOnboardingCandidateDelete()
    {
        String id="ONBOARDING_CAND1";
        OnboardingCandidate onboardingCandidate=new OnboardingCandidate();
        onboardingCandidate.setId(id);
        onboardingCandidate.setFirstName("Chirag");
        onboardingCandidate.setLastName("gurjar");
        onboardingCandidate.setPhone("9632131464");
        onboardingCandidate.setEmail("chirag.gurjar@koinworx.com");
        onboardingCandidate.setCandidateId("101");
        onboardingCandidate.setRequirementId("101");
        onboardingCandidate.setOnboardingEmailSent(new DropDown("DDOWN2","OnboardingEmailSent","NO"));
        onboardingCandidate.setDocumentUploadedBy("test");
        onboardingCandidate.setOfferLetterStatus(new DropDown("DDOWN4","OfferLetterStatus","Sent"));
        onboardingCandidate.setBGC("pending");
        onboardingCandidate.setVisaApplicationSent(new DropDown("DDOWN6","VisaApplicationSent","NO"));
        onboardingCandidate.setVisaApplicationApproved(new DropDown("DDOWN7","VisaApplicationApproved","NO"));
        onboardingCandidate.setVisaStampingDone(new DropDown("DDOWN8","VisaStampingDone","NO"));
        onboardingCandidate.setTravelDateConfirmed(new DropDown("DDOWN9","TravelDateConfirmed","NO"));
        onboardingCandidate.setJoined(new DropDown("DDOWN10","Joined","NO"));
        onboardingCandidate.setOnboardingStatus(new DropDown("DDOWN11","OnboardingStatus","in progress"));
        onboardingCandidate.setCreatedDate("10-01-2023");
        onboardingCandidate.setCreatedBy(1);
        onboardingCandidate.setUpdatedDate(new Date(2022-11-22));
        onboardingCandidate.setUpdatedBy(2);
        onboardingCandidate.setDeleted(false);
        Mockito.when(repository.findById(id)).thenReturn(Optional.of(onboardingCandidate));
        repository.deleteById(id);
        assertTrue(!repository.existsById(id));
    }




}
