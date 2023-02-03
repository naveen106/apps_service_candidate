package com.koinworx.candidate.controller;

import com.koinworx.candidate.model.Interview;
import com.koinworx.candidate.model.Requirement;
import com.koinworx.candidate.service.InterviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
@RestController
@CrossOrigin(origins = {"http://localhost:3000","http://localhost:3001","http://localhost:3002","http://localhost:3003"})
@RequestMapping("/candidate/interview")
public class InterviewController {

    @Autowired
    private InterviewService interviewService;

    @PostMapping("/add")
    public Interview saveInterview(@Valid @RequestBody Interview interview){
        return interviewService.saveInterview(interview);
    }

    @GetMapping("/list")
    public List<Interview> getInterview() {
        return interviewService.getInterview();
    }

    @GetMapping("/{id}")
    public Interview getInterview(@PathVariable("id") String id) {
        return interviewService.getInterview(id);
    }

    @PutMapping("/update")
    public Interview updateInterview(@RequestBody Interview interview){
        return interviewService.updateInterview(interview);
    }
//    @GetMapping("/search/{requirementId}")
//    public List<Interview>  findByReqId(@PathVariable ("requirementId") String requirementId){
//        return interviewService.findByReqId(requirementId);
//    }
}
