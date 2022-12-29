package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "propose_requirement")
public class ProposeRequirement {
    @Id
    private String id;
    private String candidateId;
    private String requirementId;
    private String requirementName;
    private String onboardingStatus;
    private Boolean deleted = false;
    //private boolean deleted = Boolean.FALSE;

}
