package com.koinworx.candidate;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class CandidateApplicationTests {

	@Autowired
	private CandidateService service;
	@MockBean
	private CandidateRepository repository;

	List<Integer> addSkills;
	List<Integer> addSkillsNegative;

	public void setAddSkills(List<Integer> addSkills) {
		addSkills.add(1);
		addSkills.add(2);
		addSkills.add(3);
	}

	public List<Integer> getAddSkills() {
		return addSkills;
	}

	public void setaddSkillsNegative(List<Integer> addSkillsNegative){
		addSkillsNegative.add(-1);
		addSkillsNegative.add(-2);
		addSkillsNegative.add(-3);
	}

	public List<Integer> getAddSkillsNegative(){
		return addSkillsNegative;
	}



	@Test
	public void saveCandidateTest() {

		Candidate candidate = new Candidate();
		candidate.setId("koinworx101");
		candidate.setFirstName("Arvind");
		candidate.setLastName("Bhandari");
		candidate.setPhone("5789857556");
		candidate.setEmail("arvind.bhandari@koinworx.com");
	    candidate.setSkills(getAddSkills());
		candidate.setExperienceInYear("2");
		candidate.setExperienceInMonth("2");
		candidate.setNoticePeriod("6 month");
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTCRS("25000");
		candidate.setExpectedCTCEuroGross("350000");
		candidate.setExpectedCTCEuroInHand("300000");
		candidate.setLocation(12L);
		candidate.setApplicationInProcessWithAnyCompany("na");
		candidate.setFileId("7898");
		candidate.setCreatedDate("24-11-2022");
		candidate.setCreatedBy(1);
		candidate.setUpdatedDate(new Date(2022-11-22));
		candidate.setUpdatedBy(1);
		candidate.setDeleted(true);

		when(repository.save(candidate)).thenReturn(candidate);
		assertEquals(candidate,service.saveCandidate(candidate));
	}
	@Test
	public void getCandidateTest() {
		when(repository.findAll()).thenReturn(Stream.of(new Candidate("1","Asif","Pathan","1234","arvind.bhandari@koinworx.com",getAddSkills(),"3","2","2","6","2","3","3",12L,"na","7","12",1,new Date(25-11-2022),1,Boolean.TRUE)).collect(Collectors.toList()));
		assertEquals(1,service.getCandidate().size());

	}

	@Test
	public void getCandidateIdTest()
	{
		String id="Koinworx1";
		Candidate candidate=new Candidate();
		candidate.setId(id);
		candidate.setFirstName("Arvind");
		candidate.setLastName("Bhandari");
		candidate.setPhone("5789857556");
		candidate.setEmail("arvind.bhandari@koinworx.com");
        candidate.setSkills(getAddSkills());
		candidate.setExperienceInYear("2");
		candidate.setExperienceInMonth("2");
		candidate.setNoticePeriod("6 month");
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTCRS("25000");
		candidate.setExpectedCTCEuroGross("350000");
		candidate.setExpectedCTCEuroInHand("300000");
		candidate.setLocation(12L);
		candidate.setApplicationInProcessWithAnyCompany("na");
		candidate.setFileId("7898");
		candidate.setCreatedDate("24-11-2022");
		candidate.setCreatedBy(1);
		candidate.setUpdatedDate(null);
		candidate.setUpdatedBy(1);
		candidate.setDeleted(true);

		Mockito.when(repository.findById(id)).thenReturn(Optional.of(candidate));
		assertEquals("Arvind", service.getCandidate(id).getFirstName());

	}

	@Test
	public void getCandidateNameTestNotNull() {
		Candidate candidate = new Candidate();
		candidate.setId("CAN101");
		candidate.setFirstName(null);
		candidate.setLastName(null);
		candidate.setPhone(null);
		candidate.setEmail(null);
		candidate.setSkills(null);
		candidate.setExperienceInYear(null);
		candidate.setExperienceInMonth(null);
		candidate.setNoticePeriod(null);
		candidate.setCurrentCTC(null);
		candidate.setExpectedCTCRS(null);
		candidate.setExpectedCTCEuroGross(null);
		candidate.setExpectedCTCEuroInHand(null);
		candidate.setLocation(null);
		candidate.setApplicationInProcessWithAnyCompany(null);
		candidate.setFileId("7898");
		candidate.setCreatedDate("24-11-2022");
		candidate.setCreatedBy(null);
		candidate.setUpdatedDate(null);
		candidate.setUpdatedBy(null);
		candidate.setDeleted(true);
		Mockito.when(repository.save(candidate)).thenReturn(candidate);
		assertNull("Candidate First name should not be null", service.saveCandidate(candidate).getFirstName());
		assertNull("Candidate Last name should not be null", service.saveCandidate(candidate).getLastName());
		assertNull("Phone should not be null", service.saveCandidate(candidate).getPhone());
		assertNull("Email should not be null", service.saveCandidate(candidate).getEmail());
		assertNull("Skills should not be null", service.saveCandidate(candidate).getSkills());
		assertNull("Experience in year should not be null", service.saveCandidate(candidate).getExperienceInYear());
		assertNull("Experience in month should not be null", service.saveCandidate(candidate).getExperienceInMonth());
		assertNull("Notice period should not be null", service.saveCandidate(candidate).getNoticePeriod());
		assertNull("Current ctc should not be null", service.saveCandidate(candidate).getCurrentCTC());
		assertNull("Expected ctc Rs should not be null", service.saveCandidate(candidate).getExpectedCTCRS());
		assertNull("Expected Ctc euro should not be null", service.saveCandidate(candidate).getExpectedCTCEuroGross());
		assertNull("Expected Ctc Euro in hand should not be null", service.saveCandidate(candidate).getExpectedCTCEuroInHand());
		assertNull("Location should not be null", service.saveCandidate(candidate).getLocation());
		assertNull("Company name should not be null", service.saveCandidate(candidate).getApplicationInProcessWithAnyCompany());
		assertNull("Created by should not be null", service.saveCandidate(candidate).getCreatedBy());
		assertNull("update date should not be null", service.saveCandidate(candidate).getUpdatedDate());
		assertNull("updated by should not be null", service.saveCandidate(candidate).getUpdatedBy());

	}
	@Test
	public void getCandidateCreatedByTestNegative()
	{
		Candidate candidate=new Candidate();
		candidate.setId("CAN101");
		candidate.setFirstName("Arvind");
		candidate.setLastName("Bhandari");
		candidate.setPhone("5789857556");
		candidate.setEmail("arvind.bhandari@koinworx.com");
		candidate.setSkills(getAddSkillsNegative());
		candidate.setExperienceInYear("2");
		candidate.setExperienceInMonth("2");
		candidate.setNoticePeriod("6 month");
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTCRS("25000");
		candidate.setExpectedCTCEuroGross("350000");
		candidate.setExpectedCTCEuroInHand("300000");
		candidate.setLocation(12L);
		candidate.setApplicationInProcessWithAnyCompany("na");
		candidate.setFileId("7898");
		candidate.setCreatedDate("24-11-2022");
		candidate.setCreatedBy(-1);
		candidate.setUpdatedDate(new Date(25-11-2022));
		candidate.setUpdatedBy(1);
		candidate.setDeleted(true);

		Mockito.when(repository.save(candidate)).thenReturn(candidate);
		assertFalse("created by can not be negative",service.saveCandidate(candidate).getCreatedBy()>=0);
	}

}