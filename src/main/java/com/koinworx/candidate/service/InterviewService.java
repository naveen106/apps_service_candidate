package com.koinworx.candidate.service;

import com.koinworx.candidate.model.Interview;

import java.util.List;

public interface InterviewService {

    public Interview saveInterview(Interview interview);

    public List<Interview> getInterview();

    public Interview getInterview(String id);

    public long getInterviewSequenceNo();
    
    Interview updateInterview(Interview interview);
}
