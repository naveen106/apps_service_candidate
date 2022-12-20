package com.koinworx.candidate.service;

import com.koinworx.candidate.model.ProposeRequirement;

import java.util.List;

public interface ProposeRequirementService {

    public ProposeRequirement saveProposedRequirement(ProposeRequirement proposeRequirement);

    public List<ProposeRequirement> getProposedRequirement();

    public ProposeRequirement getProposedRequirement(String id);

    public List<ProposeRequirement> getCandidateRequirmentByCandidateId(String candidateId);

    public List<ProposeRequirement> getCandidateRequirmentByRequirementId(String requirementId);

    public List<ProposeRequirement> getCandidateRequirmentFirstName(String firstName);

    public List<ProposeRequirement> getCandidateByRequirementName(String requirementName, String candidateId);

    public long getCandidateRequirementSequenceNo();


    public void updateProposeRequirement(ProposeRequirement proposeRequirement);


    public void  deleteProposeRequirement(ProposeRequirement proposeRequirement );
}
