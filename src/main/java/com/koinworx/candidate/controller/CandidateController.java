package com.koinworx.candidate.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.koinworx.candidate.exception.ErrorDetails;
import com.koinworx.candidate.model.Candidate;
import com.koinworx.candidate.model.DropDown;
import com.koinworx.candidate.model.Requirement;
import com.koinworx.candidate.repository.CandidateRepository;
import com.koinworx.candidate.service.CandidateService;
import com.koinworx.candidate.service.FileService;
import com.koinworx.candidate.service.GenericModuleRestClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.unbrokendome.jackson.beanvalidation.BeanValidationModule;

import javax.validation.Validation;
import javax.validation.ValidatorFactory;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

@RestController
@Validated
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001", "http://localhost:3002", "http://localhost:3003"})
@RequestMapping("/candidate")
public class CandidateController {
	Logger logger = LoggerFactory.getLogger(CandidateController.class);
	@Autowired
	private CandidateService candidateService;
	@Autowired
	private FileService fileService;
	@Autowired
	private MongoTemplate mongoTemplate;

	@Autowired
	private CandidateRepository candidateRepository;

	@Autowired
	private GenericModuleRestClient restClient;
	@PostMapping("/add")
	public Candidate saveCandidate(@RequestParam("candidate") String candidate, @RequestParam("file") MultipartFile file) throws IOException {
		ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
		BeanValidationModule module = new BeanValidationModule(factory);
		ObjectMapper mapper = new ObjectMapper().registerModule(module);
		Candidate candidateEntity = mapper.readValue(candidate, Candidate.class);
		String fileId = fileService.addFile(file);
		candidateEntity.setFileId(fileId);
		candidateEntity.setCreatedDate(candidateService.getCurrentDate());
		return candidateService.saveCandidate(candidateEntity);
	}

	@GetMapping("/list")
	public List<Candidate> getCandidates() {
		List<DropDown> dropdownList = restClient.getDropdownList();


		Map<String, DropDown> dropdownMap = dropdownList.stream()
				.collect(Collectors.toMap(DropDown::getId, Function.identity(), (v1, v2) -> v1));

		List<Candidate> canList = candidateService.getCandidate();

		for (Candidate candidate : canList) {
			List<DropDown> candidateSkills = candidate.getSkills();

//			for (DropDown ddown : candidateSkills){
//				skills.add(dropdownMap.get(ddown.getId()));
//			}

			//doing the same thing as above for loop, but efficiently
			List<DropDown> skills = candidateSkills.stream().map(
							skill -> dropdownMap.get(skill.getId()))
					.collect(Collectors.toList());

			candidate.setLocation(dropdownMap.get(candidate.getLocation().getId()));
			candidate.setCurrency(dropdownMap.get(candidate.getCurrency().getId()));
			candidate.setSkills(skills);
		}

		return canList;
//		ArrayList<String> list=null;
//
//		for(Candidate obj:canList) {
//			System.out.println("dropdownList:::"+dropdownList);
//			list=new ArrayList<>();
//			for(DropDown dp:dropdownList) {
//
//				for(int i=0;i<obj.getSkills().size();i++) {
//
//					if (obj.getSkills().get(i).equals(dp.getId())) {
//						list.add(dp.getValue());
//					}
//				}
//				if(obj.getLocation().equals(dp.getId())){
//					obj.setLocation(dp.getValue());
//				}
//if(obj.getCurrency().equals(dp.getId())){
//	obj.setCurrency(dp.getValue());
//}
//
//			}
//			obj.setSkills(list);
//		}
		//return canList;

		//eturn candidateService.getCandidate();
	}


	@GetMapping("/{id}")
	public Candidate getCandidate(@PathVariable("id") String id) {

		List<DropDown> dropdownList = restClient.getDropdownList();
		Candidate candidate = candidateService.getCandidate(id);

		//map(dropDownId, dropdown obj), //Function.identity() will return dropdown object.
		Map<String, DropDown> dropdownMap = dropdownList.stream()
				.collect(Collectors.toMap(DropDown::getId, Function.identity(), (v1, v2) -> v1));

		List<DropDown> candidateSkills = candidate.getSkills();
		List<DropDown> skills = candidateSkills.stream().map(
						skill -> dropdownMap.get(skill.getId()))
				.collect(Collectors.toList());

		candidate.setSkills(skills);
		candidate.setLocation(dropdownMap.get(candidate.getLocation().getId()));
		candidate.setCurrency(dropdownMap.get(candidate.getCurrency().getId()));


//		ArrayList<String> list=new ArrayList<>();
//		for(DropDown dp:dropdownList) {
//			for(int i=0;i<candidate.getSkills().size();i++) {
//
//				if (candidate.getSkills().get(i).equals(dp.getId())) {
//					list.add(dp.getValue());
//				}
//			}
//			if(candidate.getLocation().equals(dp.getId())){
//				candidate.setLocation(dp.getValue());
//			}
//			if(candidate.getCurrency().equals(dp.getId())){
//				candidate.setCurrency(dp.getValue());
//			}
//		}
//		candidate.setSkills(list);
		return candidate;
	}

	@GetMapping("/propose/{candidateId}/{requirementName}")
	public List<Requirement> getRequirements(@PathVariable("requirementName") String requirementName, @PathVariable("candidateId") String candidateId) {
		return candidateService.getRequirements(requirementName, candidateId);
	}

	//to be called by Requirement module webClient.
	@GetMapping("/getCanByName/{candidateName}")
	public List<Candidate> getAllCandidates(@PathVariable("candidateName") String candidateName) {
		return candidateService.getCandidateByFirstName(candidateName);
	}

	@GetMapping("/search")
	public ResponseEntity<ErrorDetails> getCandidateName() {

		String errorMessageDescription = "please Enter first letter";
		ErrorDetails errorDetails = new ErrorDetails(new Date(), errorMessageDescription);
		return new ResponseEntity<>(errorDetails, HttpStatus.BAD_REQUEST);

	}

//	@GetMapping("/propose/{reqId}/{candidateName}")
//	public List<Candidate>getNonProposedCandidates(@PathVariable("reqId") String reqId, @PathVariable("candidateName") String candidateName){
//		return candidateService.getNonProposedCandidates(reqId, candidateName);
//	}

	@GetMapping("/search/{firstName}")
	public List<Candidate> getCandidateByFirstName(@PathVariable("firstName") String firstName) {
		return candidateService.getCandidateByFirstName(firstName);
	}

	@PutMapping("/update")
	@ResponseBody
	public String updateCandidate(@RequestParam("candidate") String candidate,@RequestParam(value = "file", required = false) MultipartFile file) throws JsonProcessingException {
		String fileId = "";

		ValidatorFactory factory = Validation.byDefaultProvider().configure().buildValidatorFactory();
		BeanValidationModule module = new BeanValidationModule(factory);
		ObjectMapper mapper = new ObjectMapper().registerModule(module);
		Candidate candidateEntity = mapper.readValue(candidate, Candidate.class);
		Optional<Candidate> candidateEnt = candidateRepository.findById(candidateEntity.getId());
		if (!candidateEnt.isPresent()) {
			return "Candidate not found";
		}
		Candidate canEnt = new Candidate();
		if (candidateEnt.isPresent()) {
			canEnt = candidateEnt.get();
		}
		canEnt.setFirstName(candidateEntity.getFirstName());
		canEnt.setLastName(candidateEntity.getLastName());
		canEnt.setPhone(candidateEntity.getPhone());
		canEnt.setEmail(candidateEntity.getEmail());
		canEnt.setSkills(candidateEntity.getSkills());
		canEnt.setExperienceInYear(candidateEntity.getExperienceInYear());
		canEnt.setExperienceInMonth(candidateEntity.getExperienceInMonth());
		canEnt.setNoticePeriod(candidateEntity.getNoticePeriod());
		canEnt.setCurrency(candidateEntity.getCurrency());
		canEnt.setLocation(candidateEntity.getLocation());
		canEnt.setApplicationInProcessWithAnyCompany(candidateEntity.getApplicationInProcessWithAnyCompany());
		if(file==null){
			canEnt.setFileId(candidateEnt.get().getFileId());
		}else if(!file.isEmpty()){
			try {
				fileId = fileService.addFile(file);
			} catch (Exception e) {
				return "could not upload the file: " + file.getOriginalFilename() + " . Error: " + e.getMessage();
			}
			canEnt.setFileId(fileId);
		}
		candidateRepository.save(canEnt);
		candidateService.updateCandidate(canEnt);
		return "candidate updated successfully";
	}


	@DeleteMapping("/remove")
	@ResponseBody
	public String deleteCandidate(@RequestBody Candidate candidate){
		if(candidate == null)
			return "Candidate must not be null";
		candidateService.deleteCandidate(candidate);
		return "Candidate deleted successfully";
	}
	
	
	
	
}
