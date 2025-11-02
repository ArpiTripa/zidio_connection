package com.zidioconnection.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidioconnection.DTO.ApplicationDTO;
import com.zidioconnection.Entity.Application;
import com.zidioconnection.Enum.ApplicationStatus;
import com.zidioconnection.Repository.ApplicationRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    @Autowired
    private ApplicationRepository appRepo;

    public Application apply(String jobseekerId, ApplicationDTO dto) {
        Application app = new Application();
        app.setJobseekerId(jobseekerId);
        app.setRecuriterId(dto.getRecuriterId());
        app.setJobId(dto.getJobId());
        app.setAppliedDate(LocalDateTime.now());
        app.setStatus(dto.getStatus());

        return appRepo.save(app);
    }
    public List<Application>getByJobSeekerId(String jobseekerId){
    	return appRepo.findByJobseekerId(jobseekerId);
    }
    public List<Application>getByRecuriterId(String recuriterId){
    	return appRepo.findByRecuriterId(recuriterId);
    }

    public List<Application>getByJobId(Long jobId){
    	return appRepo.findByJobId(jobId);
    }
    public Application updateApplicationStatus(Long id,ApplicationStatus status) {
    	Application application= new Application();
    	appRepo.findById(id).orElseThrow(()->new RuntimeException("Application not found"));
    	application.setStatus(status);
    	return appRepo.save(application);
    }
}



