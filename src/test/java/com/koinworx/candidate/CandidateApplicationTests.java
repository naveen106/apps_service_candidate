package com.koinworx.candidate;

import static com.mongodb.assertions.Assertions.*;
import static org.junit.Assert.assertThat;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import com.mongodb.assertions.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

import java.util.ArrayList;
import java.util.List;


@RunWith(SpringRunner.class)
@SpringBootTest
class CandidateApplicationTests {

	@Autowired
	private CandidateService service;
	@MockBean
	private CandidateRepository repository;


	@Test
	public void saveCandidateTest(){

		Candidate candidate=new Candidate();
		candidate.setId(101L);
		candidate.setFirstName("Arvind");
		candidate.setLastName("Bhandari");
		candidate.setPhone("5789857556");
		candidate.setEmail("arvind.bhandari@koinworx.com");
		candidate.setSkills(1L);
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

		when(repository.save(candidate)).thenReturn(candidate);
		assertEquals(candidate,service.saveCandidate(candidate));
	}
	@Test
	public void getCandidateTest()
	{
		when(repository.findAll()).thenReturn(Stream
				.of(new Candidate(101L,"test","test","7895654452","test@gmail.com",1L, "2","2","2 month","250000","450000", "47500000", "45000000", 5L,"NA", "7895")).collect(Collectors.toList()));
		assertEquals(1,service.getCandidate().size());
	}
	@Test
	public void getCandidateIdTest()
	{
		Long id=101L;
		Candidate candidate=new Candidate();
		candidate.setId(101L);
		candidate.setFirstName("Arvind");
		candidate.setLastName("Bhandari");
		candidate.setPhone("5789857556");
		candidate.setEmail("arvind.bhandari@koinworx.com");
		candidate.setSkills(1L);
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

		Mockito.when(repository.findById(id)).thenReturn(Optional.of(candidate));
		assertEquals("Arvind",service.getCandidate(id).getFirstName());

	}


}
