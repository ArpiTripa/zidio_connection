package com.zidio_connection.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.Entity.JobPost;
import com.zidioconnection.Service.JobPostService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobposts")
@RequiredArgsConstructor
public class JobPostController {

	@Autowired
	private  JobPostService jobpostService;
	
	
	@PostMapping("/post/{recuriterId}")
	public ResponseEntity<JobPost>postJob(@PathVariable String recuriterId,@RequestBody JobPost dto){
		return ResponseEntity.ok(jobpostService.createJob(recuriterId, dto));		
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<JobPost>>getAllJob(){
		return ResponseEntity.ok(jobpostService.getAllJob());
	}
	@GetMapping("/recuriter/{recuriterId}")
	public ResponseEntity<List<JobPost>>getRecuriter(@PathVariable Long recuriterId){
		return ResponseEntity.ok(jobpostService.getJobByRecuriter(recuriterId));
	}
	@GetMapping("/search/{jobTitle}")
	public ResponseEntity<List<JobPost>> getByJobTitle(@PathVariable String jobTitle) {
	    return ResponseEntity.ok(jobpostService.getJobByJobTitle(jobTitle));
	}
}
