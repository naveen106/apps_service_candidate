package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Document(collection = "CO_Education")
public class COEducation {
    @Id private String id;
    private String degree;
    private long passingYear;
    private String university;
    private String country;
    //private ArrayList<String> certificates;
}
