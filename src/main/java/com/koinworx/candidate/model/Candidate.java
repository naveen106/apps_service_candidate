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
import java.util.ArrayList;
import java.util.Date;
import java.util.List;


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
	private  List<Integer> skills;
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
	@NotNull(message = "created by should not be null")
	private Integer createdBy;
	@NotNull(message = "updated date should not be null")
	private Date updatedDate;
	@NotNull(message = "update by should not be null")
	private Integer updatedBy;
	private Boolean deleted;
}
