package com.koinworx.candidate.model;

import lombok.Builder;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.unbrokendome.jackson.beanvalidation.JsonValidated;

import java.util.Date;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;


@Document(collection = "candidate")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonValidated
public class Candidate {
	
	@Id
	private String id;
	@NotNull(message = "candidate first name should not be null")
	private String firstName;
	@NotNull(message = "candidate last name should not be null")
	private String lastName;
	@NotNull(message = "Phone no should not be null")
	private String phone;
	@Email(regexp = "[a-z0-9._%+-]+@[a-z0-9.-]+\\.[a-z]{2,3}",
			flags = Pattern.Flag.CASE_INSENSITIVE)
	@NotNull(message = "email should not be null")
	private String email;
	@NotNull(message = "skills should not be null")
	private Long skills;
	@NotNull(message = "year should not be null")
	private String experienceInYear;
	@NotNull(message = "month should not be null")
	private String experienceInMonth;
	@NotNull(message = "notice period should not be null")
	private String noticePeriod;
	@NotNull(message = "current ctc should not be null")
	private String currentCTC;
	@NotNull(message = "expected ctc should not be null")
	private String expectedCTCRS;
	@NotNull(message = "ctc euro gross should not be null")
	private String expectedCTCEuroGross;
	@NotNull(message = "ctc euro in hand should not be null")
	private String expectedCTCEuroInHand;
	@NotNull(message = "location should not be null")
	private Long location;
	@NotNull(message = "value should not be null")
	private String applicationInProcessWithAnyCompany;
	private String fileId;

	private String createdDate;
	private Integer createdBy;
	private Date updatedDate;
	private Integer updatedBy;
	private Boolean deleted;

	public Candidate(String koinworx101, String test, String test1, String s, String s1, long l, String s2, String s3, String s4, String s5, String s6, String s7, String s8, long l1, String na, String s9) {

	}
}
