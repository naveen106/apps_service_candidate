package com.koinworx.candidate.service;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.koinworx.candidate.helper.LoadFile;

public interface FileService {

	public String addFile(MultipartFile upload) throws IOException;
	
	public LoadFile downloadFile(String id) throws IllegalStateException, IOException;
}