package com.koinworx.candidate.service;

import com.koinworx.candidate.model.COExperience;
import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;

public interface COExperienceService {
  
  CandidateOnboarding saveExperience(CandidateOnboarding co, ArrayList<MultipartFile> expFileList) throws IOException;
  
}
