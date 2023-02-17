package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "interview")
public class Interview {

    @Id
    private String id;
    private String proposeCandidateId;
    private String candidateId;
    private String requirementId;
    private LocalDateTime interviewDateTime;
    private LocalDateTime availability1;
    private LocalDateTime availability2;
    private String createdDate;
    private Integer createdBy;
    private Date updatedDate;
    private Integer updatedBy;
    private Boolean deleted = false;

}

