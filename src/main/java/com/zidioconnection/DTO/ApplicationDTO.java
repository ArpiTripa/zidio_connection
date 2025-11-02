package com.zidioconnection.DTO;

import com.zidioconnection.Enum.ApplicationStatus;
import com.zidioconnection.DTO.ApplicationDTO;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class ApplicationDTO {

	private Long jobId;
	private String recuriterId;
	private ApplicationStatus status;
	
	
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
	public ApplicationStatus getStatus() {
		return status;
	}

	public void setStatus(ApplicationStatus status) {
		this.status = status;
	}
}
