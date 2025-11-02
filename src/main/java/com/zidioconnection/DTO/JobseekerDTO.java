package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class JobseekerDTO {
	
	private Long id;
	private Long userId;
	private String jobseekerfullName;
	private String jobseekerEmail;
    private String universityName;
    private String EducationalStream;
    private String passoutYear;
    private String skills;
    private String resumeUrl;
    private String certificateJpg;
    
    
    
    
  //using getter & setters
    
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getJobseekerfullName() {
		return jobseekerfullName;
	}
	public void setJobseekerfullName(String jobseekerfullName) {
		this.jobseekerfullName = jobseekerfullName;
	}
	public String getJobseekerEmail() {
		return jobseekerEmail;
	}
	public void setJobseekerEmail(String jobseekerEmail) {
		this.jobseekerEmail = jobseekerEmail;
	}
	public String getUniversityName() {
		return universityName;
	}
	public void setUniversityName(String universityName) {
		this.universityName = universityName;
	}
	public String getEducationalStream() {
		return EducationalStream;
	}
	public void setEducationalStream(String educationalStream) {
		this.EducationalStream = educationalStream;
	}
	public String getPassoutYear() {
		return passoutYear;
	}
	public void setPassoutYear(String passoutYear) {
		this.passoutYear = passoutYear;
	}
	public String getSkills() {
		return skills;
	}
	public void setSkills(String skills) {
		this.skills = skills;
	}
	public String getResumeUrl() {
		return resumeUrl;
	}
	public void setResumeUrl(String resumeUrl) {
		this.resumeUrl = resumeUrl;
	}
	public String getCertificateJpg() {
		return certificateJpg;
	}
	public void setCertificateJpg(String certificateJpg) {
		this.certificateJpg = certificateJpg;
	}
    

    
    
    
    
    
}
