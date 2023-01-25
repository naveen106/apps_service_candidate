package com.koinworx.candidate.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.unbrokendome.jackson.beanvalidation.JsonValidated;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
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
	private List<DropDown> skills;
	@NotNull(message = "year should not be null")
	private String experienceInYear;
	@NotNull(message = "month should not be null")
	private String experienceInMonth;
	@NotNull(message = "notice period should not be null")
	private String noticePeriod;
	@NotNull(message = "Please provide currency name.")
	private DropDown currency;
	
	@NotNull(message = "current ctc should not be null")
	private String currentCTC;
	@NotNull(message = "expected ctc should not be null")
	private String expectedCTC;
	@NotNull(message = "ctc gross should not be null")
	private String expectedCTCGross;
	@NotNull(message = "ctc in hand should not be null")
	private String expectedCTCInHand;
//	@NotNull(message = "location should not be null")
//	private DropDown location;
    @NotNull(message = "country should not be null")
	private DropDown country;
	@NotNull(message = "city should not be null")
	private String city;
	@NotNull(message = "Expected Joining Date should not be null")
	private String expectedJoiningDate;
	@NotNull(message = "Last Working Date in Current Company should not be null")
	private String lastWorkingDateInCurrentCompany;
	@NotNull(message = "Expected CTC Onsite should not be null")
	private String expectedCTCOnsite;
	@NotNull(message = "Expected Gross CTC Onsite should not be null")
	private String expectedGrossCTCOnsite;
	@NotNull(message = "Application In Process With Any Company should not be null")
	private String applicationInProcessWithAnyCompany;
	private String fileId;

	private String createdDate;
	private Integer createdBy;
	private Date updatedDate;
	private Integer updatedBy;
	private Boolean deleted = false;
	//private boolean deleted = Boolean.FALSE;

}
