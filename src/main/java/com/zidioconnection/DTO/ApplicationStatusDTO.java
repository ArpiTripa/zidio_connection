package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class ApplicationStatusDTO {

	
	private int totalJobApplications;
	private int shortlisted;
	private int rejected;
	private int pendingApplication;
	private int interviewProcess;
	
	
	public int getTotalJobApplications() {
		return totalJobApplications;
	}
	public void setTotalJobApplications(int totalJobApplications) {
		this.totalJobApplications = totalJobApplications;
	}
	public int getShortlisted() {
		return shortlisted;
	}
	public void setShortlisted(int shortlisted) {
		this.shortlisted = shortlisted;
	}
	public int getRejected() {
		return rejected;
	}
	public void setRejected(int rejected) {
		this.rejected = rejected;
	}
	public int getPendingApplication() {
		return pendingApplication;
	}
	public void setPendingApplication(int pendingApplication) {
		this.pendingApplication = pendingApplication;
	}
	public int getInterviewProcess() {
		return interviewProcess;
	}
	public void setInterviewProcess(int interviewProcess) {
		this.interviewProcess = interviewProcess;
	}
	
	
	
}
