package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "propose_requirement")
public class ProposeRequirement {
    @Id
    private String id;
    private String candidateId;
    private String requirementId;
    private String firstName;
    private String lastName;
    private String requirementName;
    private String onboardingStatus;

}
