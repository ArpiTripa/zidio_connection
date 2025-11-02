package com.zidioconnection.Entity;

import javax.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="jobseekers")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Jobseeker {

	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
  private Long id;
	//user is primary key and rest is foriegn key
	//it will fetch from user id so we need database table
	private Long userId;
	private String jobseekerFullName;
	private String jobseekerEmail;
    private String universityName;
    private String EducationalStream;
    private String passoutYear;
    private String skills;
    private String resumeUrl;
    private String certificateJpg;
    

    //using getter and setters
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
	public String getJobseekerFullName() {
		return jobseekerFullName;
	}
	public void setJobseekerfullName(String jobseekerfullName) {
		this.jobseekerFullName = jobseekerfullName;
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
	public String getSkill() {
		return skills;
	}
	public void setSkill(String skills) {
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
