package com.koinworx.candidate.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unbrokendome.jackson.beanvalidation.JsonValidated;

import javax.validation.constraints.NotNull;


@Document(collection = "candidate")
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonValidated
public class Candidate {
	
	@Id
	private String id;
	@NotNull(message = "requirement type should not be null")
	private String firstName;
	private String lastName;
	private String phone;
	private String email;
	private Long skills;
	private String experienceInYear;
	private String experienceInMonth;
	private String noticePeriod;
	private String currentCTC;
	private String expectedCTCRS;
	private String expectedCTCEuroGross;
	private String expectedCTCEuroInHand;
	private Long location;
	private String applicationInProcessWithAnyCompany;
	private String fileId;
}
