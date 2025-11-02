package com.zidioconnection.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.zidioconnection.DTO.JobseekerDTO;
import com.zidioconnection.Entity.Jobseeker;
import com.zidioconnection.Repository.JobseekerRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobseekerService {

    @Autowired
    private JobseekerRepository jobseekerRepo;

    public Jobseeker createJobseekerProfile(Long userId, JobseekerDTO dto) {
        Jobseeker jobseek = new Jobseeker();
        jobseek.setUserId(userId);
        jobseek.setJobseekerfullName(dto.getJobseekerfullName());
        jobseek.setJobseekerEmail(dto.getJobseekerEmail());
        jobseek.setUniversityName(dto.getUniversityName());
        jobseek.setEducationalStream(dto.getEducationalStream());
        jobseek.setPassoutYear(dto.getPassoutYear());
        jobseek.setResumeUrl(dto.getResumeUrl());
        jobseek.setCertificateJpg(dto.getCertificateJpg());

        return jobseekerRepo.save(jobseek);
    }

    public Jobseeker getJobseekerProfile(Long userId) {
        return jobseekerRepo.findByuserId(userId)
                .orElseThrow(() -> new RuntimeException("Jobseeker not found"));
    }
}
