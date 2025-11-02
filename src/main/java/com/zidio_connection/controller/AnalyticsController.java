package com.zidio_connection.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.DTO.UserStatusDTO;

import com.zidioconnection.DTO.ApplicationStatusDTO;
import com.zidioconnection.DTO.CourseStatusDTO;
import com.zidioconnection.DTO.JobStatusDTO;
import com.zidioconnection.DTO.SubscriptionStatusDTO;
import com.zidioconnection.Service.AnalyticsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticService;

    @GetMapping("/api/dashboard/users")
    public ResponseEntity<UserStatusDTO> userStatus() {
        return ResponseEntity.ok(analyticService.fetchUserStatus());
    }

    @GetMapping("/api/dashboard/jobs")
    public ResponseEntity<JobStatusDTO> jobstatus() {
        return ResponseEntity.ok(analyticService.fetchJobStatus());
    }

    @GetMapping("/api/dashboard/applications")
    public ResponseEntity<ApplicationStatusDTO> applicationstatus() {
        return ResponseEntity.ok(analyticService.fetchApplicationStatus());
    }
    
    
    @GetMapping("/courses")
    public ResponseEntity<CourseStatusDTO>getCourseStatus(){
    	return ResponseEntity.ok(analyticService.fetchCourseStatus());
    	
    }

    @GetMapping("/subscriptions")
    public ResponseEntity<SubscriptionStatusDTO> getSubscriptionStatus(){
    	return ResponseEntity.ok(analyticService.fetchSubscriptionStatus());
    }
    
}
