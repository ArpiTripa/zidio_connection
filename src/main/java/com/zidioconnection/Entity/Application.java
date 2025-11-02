package com.zidioconnection.Entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import com.zidioconnection.Enum.ApplicationStatus;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="applications")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Application {

	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private Long id;
	private String jobseekerId;
	private Long jobId;
	private String recuriterId;
	
	private LocalDateTime appliedDate;
	private ApplicationStatus status;
	
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getJobseekerId() {
		return jobseekerId;
	}
	public void setJobseekerId(String jobseekerId) {
		this.jobseekerId = jobseekerId;
	}
	public Long getJobId() {
		return jobId;
	}
	public void setJobId(Long jobId) {
		this.jobId = jobId;
	}
	public String getRecuriterId() {
		return recuriterId;
	}
	public void setRecuriterId(String recuriterId) {
		this.recuriterId = recuriterId;
	}
	public LocalDateTime getAppliedDate() {
		return appliedDate;
	}
	public void setAppliedDate(LocalDateTime appliedDate) {
		this.appliedDate = appliedDate;
	}
	public ApplicationStatus getStatus() {
		return status;
	}
	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}
	
	
}
