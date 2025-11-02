package com.zidioconnection.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.JobPost;
import com.zidioconnection.Enum.JobType;
@Repository
public interface JobPostRepository extends JpaRepository<JobPost,Long> {

	List<JobPost>findByRecuriter(Long RecuriterId);
	List<JobPost>findByJobType(JobType jobType);
	List<JobPost>findByJobTitle(String jobTitle);
	List<JobPost>findByJobLocation(String jobLocation);
	List<JobPost>findByCompanyName(String CompanyName);
	
}
