package com.koinworx.candidate.helper;

import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Document(collection = "files")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class LoadFile {
	private String documentType;
	private String fileId;
	private String filename;
	private String fileType;
	private String fileSize;
	
	private  String comments;
	private byte[] file;
}
