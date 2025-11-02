package com.zidioconnection.Entity;

import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="courses")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Course {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private String courseTitle;
private String courseDescription;
private String  adminId;
private String courseCategory;
private LocalDateTime createAt;
private boolean active;
public Long getId() {
	return id;
}
public void setId(Long id) {
	this.id = id;
}
public String getCourseTitle() {
	return courseTitle;
}
public void setCourseTitle(String courseTitle) {
	this.courseTitle = courseTitle;
}
public String getCourseDescription() {
	return courseDescription;
}
public void setCourseDescription(String courseDescription) {
	this.courseDescription = courseDescription;
}
public String getAdminId() {
	return adminId;
}
public void setAdminId(String adminId) {
	this.adminId = adminId;
}

public String getCourseCategory() {
	return courseCategory;
}
public void setCourseCategory(String courseCategory) {
	this.courseCategory = courseCategory;
}
public LocalDateTime getCreateAt() {
	return createAt;
}
public void setCreateAt(LocalDateTime createAt) {
	this.createAt = createAt;
}
public boolean isActive() {
	return active;
}
public void setActive(boolean active) {
	this.active = active;
}


















}
