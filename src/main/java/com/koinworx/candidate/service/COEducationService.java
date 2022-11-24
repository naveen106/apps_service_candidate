package com.koinworx.candidate.service;

import com.koinworx.candidate.model.COEducation;
import com.koinworx.candidate.model.CandidateOnboarding;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.ArrayList;

public interface COEducationService {
  CandidateOnboarding saveEducation(CandidateOnboarding co, ArrayList<MultipartFile> eduFileList) throws IOException;
}
