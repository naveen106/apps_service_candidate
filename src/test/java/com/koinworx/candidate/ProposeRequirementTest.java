package com.koinworx.candidate;

import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.ProposeRequirement;
import com.koinworx.candidate.repository.ProposeRequirementRepository;
import com.koinworx.candidate.service.ProposeRequirementService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.Date;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;
import static org.mockito.Mockito.when;

@RunWith(SpringRunner.class)
@SpringBootTest
public class ProposeRequirementTest {
    @Autowired
    private ProposeRequirementService proposeRequirementService;

    @MockBean
    private ProposeRequirementRepository proposeRequirementRepository;

    @Test
    public void saveProposeRequirementTest(){
        ProposeRequirement proposeRequirement = new ProposeRequirement();
        proposeRequirement.setId("1");
        proposeRequirement.setCandidateId("1");
        proposeRequirement.setRequirementId("1");
        proposeRequirement.setFirstName("Asif");
        proposeRequirement.setLastName("Pathan");
        proposeRequirement.setRequirementName("java");
        proposeRequirement.setOnboardingStatus("None");

        when(proposeRequirementRepository.save(proposeRequirement)).thenReturn(proposeRequirement);
        assertEquals(proposeRequirement,proposeRequirementService.saveProposedRequirement(proposeRequirement));

    }

    @Test
    public void getProposeRequirementTest() {
        when(proposeRequirementRepository.findAll()).thenReturn(Stream.of(new ProposeRequirement("1","1","1","Asif","Pathan","java","None")).collect(Collectors.toList()));
        assertEquals(1,proposeRequirementService.getProposedRequirement().size());

    }

    @Test
    public void getProposeRequirementId(){
        String id = "1";
        ProposeRequirement proposeRequirement = new ProposeRequirement();
        proposeRequirement.setId(id);
        proposeRequirement.setCandidateId("1");
        proposeRequirement.setRequirementId("1");
        proposeRequirement.setFirstName("Asif");
        proposeRequirement.setLastName("Pathan");
        proposeRequirement.setRequirementName("java");
        proposeRequirement.setOnboardingStatus("None");

        Mockito.when(proposeRequirementRepository.findById(id)).thenReturn(Optional.of(proposeRequirement));
        assertEquals("Asif", proposeRequirementService.getProposedRequirement(id).getFirstName());

    }

    @Test
    public void getProposeRequirementNotNull(){
        ProposeRequirement proposeRequirement = new ProposeRequirement();
        proposeRequirement.setId("1");
        proposeRequirement.setCandidateId(null);
        proposeRequirement.setRequirementId(null);
        proposeRequirement.setFirstName(null);
        proposeRequirement.setLastName(null);
        proposeRequirement.setRequirementName(null);
        proposeRequirement.setOnboardingStatus(null);

        Mockito.when(proposeRequirementRepository.save(proposeRequirement)).thenReturn(proposeRequirement);
        assertNull("Candidate Id should not be null", proposeRequirementService.saveProposedRequirement(proposeRequirement).getCandidateId());
        assertNull("Requirement Id should not be null", proposeRequirementService.saveProposedRequirement(proposeRequirement).getRequirementId());
        assertNull("First Name should not be null", proposeRequirementService.saveProposedRequirement(proposeRequirement).getFirstName());
        assertNull("Last Name should not be null", proposeRequirementService.saveProposedRequirement(proposeRequirement).getLastName());
        assertNull("Requirement Name should not be null", proposeRequirementService.saveProposedRequirement(proposeRequirement).getRequirementName());
        assertNull("Onboarding Status should not be null", proposeRequirementService.saveProposedRequirement(proposeRequirement).getOnboardingStatus());
    }


}
