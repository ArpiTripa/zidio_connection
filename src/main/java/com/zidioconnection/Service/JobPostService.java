package com.zidioconnection.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidioconnection.Entity.JobPost;
import com.zidioconnection.Enum.JobType;
import com.zidioconnection.Repository.JobPostRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobPostService {

	@Autowired
	private JobPostRepository jobPostRepo;
	
	public JobPost createJob(String recuriterId,JobPost dto){
		JobPost job = new JobPost();
		
		job.setRecuriterId(recuriterId);
		job.setCompanyName(dto.getCompanyName());
		job.setJobTitle(dto.getJobTitle());
		job.setJobDescription(dto.getJobDescription());
		job.setJobType(dto.getJobType());
		job.setJobLocation(dto.getJobLocation());
		job.setRemote(dto.getRemote());
		job.setPostedDate(dto.getPostedDate());
		job.setDeadlineDate(dto.getDeadlineDate());
	return jobPostRepo.save(job);
		
	}
	
	public List<JobPost>getAllJob(){
		return jobPostRepo.findAll();
		}
	public List<JobPost>getJobByRecuriter(Long recuriterId){
		return jobPostRepo.findByRecuriter(recuriterId)	;
	}
	public List<JobPost>getJobByJobTitle(String jobTitle){
		return jobPostRepo.findByJobTitle(jobTitle)	;
}
	public List<JobPost>getJobByJobType(JobType jobType){
		return jobPostRepo.findByJobType(jobType);
		}
	
	public List<JobPost>searchJobByLocation(String jobLocation){
		return jobPostRepo.findByJobLocation(jobLocation);
	}
	public List<JobPost>searchJobByCompany(String companyName){
		return jobPostRepo.findByCompanyName(companyName);
	}
	public JobPost searchJobByJobId(Long id) {
		return jobPostRepo.findById(id).orElseThrow(()-> new RuntimeException("Job not found"));
	}
	}