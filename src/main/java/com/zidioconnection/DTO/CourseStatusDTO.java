package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CourseStatusDTO {

	private int TotalCourses;
	private int activeCourses;
	private int inActiveCourses;
	
	
	public int getTotalCourses() {
		return TotalCourses;
	}
	public void setTotalCourses(int totalCourses) {
		this.TotalCourses = TotalCourses;
	}
	public int getActiveCourses() {
		return activeCourses;
	}
	public void setActiveCourses(int activeCourses) {
		this.activeCourses = activeCourses;
	}
	public int getInActiveCourses() {
		return inActiveCourses;
	}
	public void setInActiveCourses(int inActiveCourses) {
		this.inActiveCourses = inActiveCourses;
	}
	
	
	
	
	
	
	
	
	
	
}
