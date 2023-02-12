package com.koinworx.candidate;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.helper.DropDown;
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

	List<DropDown> addSkills;
	List<DropDown> addSkillsNegative;

	public void setAddSkills(List<Integer> addSkills) {
		addSkills.add(1);
		addSkills.add(2);
		addSkills.add(3);
	}

	public List<DropDown> getAddSkills() {
		return addSkills;
	}

	public void setaddSkillsNegative(List<DropDown> addSkillsNegative){
		addSkillsNegative.add(new DropDown("DDOWN2","skill","Java_Developer"));;
		//addSkillsNegative.add(-2);
		//addSkillsNegative.add(-3);
	}

	public List<DropDown> getAddSkillsNegative(){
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
		candidate.setCurrency(new DropDown("DDOWN1","currency","Rupee"));
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTC("25000");
		candidate.setExpectedCTCGross("350000");
		candidate.setExpectedCTCInHand("300000");
		candidate.setCountry(new DropDown("DDOWN2","location","India"));
		candidate.setCity("xyz");
		candidate.setExpectedJoiningDate("12/10/12");
		candidate.setLastWorkingDateInCurrentCompany("12/10/12");
		candidate.setExpectedCTCOnsite("777");
		candidate.setExpectedGrossCTCOnsite("6363636");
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
		DropDown currency = new DropDown("DDOWN1","currency","Rupee");
		DropDown country = new DropDown("DDOWN2","country","India");
		when(repository.findAll()).thenReturn(Stream.of(new Candidate("1","Asif","Pathan","1234","arvind.bhandari@koinworx.com",getAddSkills(),"3","2","2",currency,"6","2","3","3",country,"pune","12/10/12","12/10/12","777","6363636","na","7","12",1,new Date(25-11-2022),1,Boolean.TRUE)).collect(Collectors.toList()));
		assertEquals(1,service.getCandidate().size());

	}

	@Test
	public void getCandidateIdTest()
	{
		String id="Koinworx1";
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
		candidate.setCurrency(new DropDown("DDOWN1","currency","Rupee"));
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTC("25000");
		candidate.setExpectedCTCGross("350000");
		candidate.setExpectedCTCInHand("300000");
		candidate.setCountry(new DropDown("DDOWN2","location","India"));
		candidate.setCity("xyz");
		candidate.setExpectedJoiningDate("12/10/12");
		candidate.setLastWorkingDateInCurrentCompany("12/10/12");
		candidate.setExpectedCTCOnsite("777");
		candidate.setExpectedGrossCTCOnsite("6363636");
		candidate.setApplicationInProcessWithAnyCompany("na");
		candidate.setFileId("7898");
		candidate.setCreatedDate("24-11-2022");
		candidate.setCreatedBy(1);
		candidate.setUpdatedDate(new Date(2022-11-22));
		candidate.setUpdatedBy(1);
		candidate.setDeleted(true);

		Mockito.when(repository.findById(id)).thenReturn(Optional.of(candidate));
		assertEquals("Arvind", service.getCandidate(id).getFirstName());

	}

	@Test
	public void getCandidateNameTestNotNull() {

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
		candidate.setCurrency(new DropDown("DDOWN1","currency","Rupee"));
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTC("25000");
		candidate.setExpectedCTCGross("350000");
		candidate.setExpectedCTCInHand("300000");
		candidate.setCountry(new DropDown("DDOWN2","location","India"));
		candidate.setCity("xyz");
		candidate.setExpectedJoiningDate("12/10/12");
		candidate.setLastWorkingDateInCurrentCompany("12/10/12");
		candidate.setExpectedCTCOnsite("777");
		candidate.setExpectedGrossCTCOnsite("6363636");
		candidate.setApplicationInProcessWithAnyCompany("na");
		candidate.setFileId("7898");
		candidate.setCreatedDate("24-11-2022");
		candidate.setCreatedBy(1);
		candidate.setUpdatedDate(new Date(2022-11-22));
		candidate.setUpdatedBy(1);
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
		assertNull("Please provide currency name.", service.saveCandidate(candidate).getCurrency());
		assertNull("Current ctc should not be null", service.saveCandidate(candidate).getCurrentCTC());
		assertNull("Expected ctc Rs should not be null", service.saveCandidate(candidate).getExpectedCTC());
		assertNull("Expected Ctc euro should not be null", service.saveCandidate(candidate).getExpectedCTCGross());
		assertNull("Expected Ctc Euro in hand should not be null", service.saveCandidate(candidate).getExpectedCTCInHand());
		assertNull("Location should not be null", service.saveCandidate(candidate).getCountry());
		assertNull("City should not be null", service.saveCandidate(candidate).getCity());
		assertNull("Expected Joining Date should not be null", service.saveCandidate(candidate).getExpectedJoiningDate());
		assertNull("Last Working Date In Current Company should not be null", service.saveCandidate(candidate).getLastWorkingDateInCurrentCompany());
		assertNull("Expected CTC Onsite should not be null", service.saveCandidate(candidate).getExpectedCTCOnsite());
		assertNull("Expected Gross CTC Onsite should not be null", service.saveCandidate(candidate).getExpectedGrossCTCOnsite());
		assertNull("Company name should not be null", service.saveCandidate(candidate).getApplicationInProcessWithAnyCompany());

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
		//candidate.setSkills(getAddSkillsNegative());
		candidate.setSkills(addSkills);
		candidate.setExperienceInYear("2");
		candidate.setExperienceInMonth("2");
		candidate.setNoticePeriod("6 month");
		candidate.setCurrency(new DropDown("DDOWN1","currency","Rupee"));
		candidate.setCurrentCTC("20000");
		candidate.setExpectedCTC("25000");
		candidate.setExpectedCTCGross("350000");
		candidate.setExpectedCTCInHand("300000");
		candidate.setCountry(new DropDown("DDOWN2","location","India"));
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