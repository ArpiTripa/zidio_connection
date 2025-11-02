package com.zidio_connection.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.DTO.ApplicationDTO;
import com.zidioconnection.Entity.Application;
import com.zidioconnection.Enum.ApplicationStatus;
import com.zidioconnection.Service.ApplicationService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

	@Autowired
	private ApplicationService appService;
	
	@PostMapping("apply/{jobseekerId")
	public ResponseEntity<Application>apply(@PathVariable String jobseekerId,@RequestBody ApplicationDTO dto){
		return ResponseEntity.ok(appService.apply(jobseekerId, dto));
		
	}
	
	@GetMapping("/jobseeker/{jobseekerId}")
	public ResponseEntity<List<Application>>getByJobseekerId(@PathVariable String jobsekerId) {
		return ResponseEntity.ok(appService.getByJobSeekerId(jobsekerId));	
	}
	@GetMapping("/recuriter/{recuriterId}")
	public ResponseEntity<List<Application>>getByrecuriterId(@PathVariable String recuriterId) {
		return ResponseEntity.ok(appService.getByRecuriterId(recuriterId));	
	}
	@GetMapping("/job/{jobId}")
	public ResponseEntity<List<Application>>getByJob(@PathVariable Long jobId ){
		return ResponseEntity.ok(appService.getByJobId(jobId));
		}
	@PutMapping("/status/{id}")
	public ResponseEntity<Application> updateStatus(@PathVariable Long id , @RequestParam ApplicationStatus status){		
		return ResponseEntity.ok(appService.updateApplicationStatus(id,status));
	
	}
}
	
	
	

