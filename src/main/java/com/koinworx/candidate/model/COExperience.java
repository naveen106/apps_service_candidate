package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Email;
import java.util.ArrayList;
import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "CO_Experience")
public class COExperience {
    @Id private String id;
    private String company;
    private String designation;
    private String startDate;
    private String endDate;
    private ArrayList<String> certificates;
    private String refName;          //ref = reference
    private String refDesignation;
    @Email
    private String refEmail;
    private long refPhone;
  
}
