package com.zidioconnection.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.Application;

@Repository
public interface ApplicationRepository extends JpaRepository<Application,String>{
	
	List<Application>findByJobseekerId(String jobseekerId);
	List<Application>findByRecuriterId(String recuriterId);
	List<Application>findByJobId(Long jobId);
	Optional<Application> findById(Long id);
	
}

