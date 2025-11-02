package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserStatusDTO {

	private int totalJobseekers;
	private int totalRecruiters;
	private int blockedUsers;
	
	public int getTotalJobseekers() {
		return totalJobseekers;
	}
	public void setTotalJobseekers(int totalJobseekers) {
		this.totalJobseekers = totalJobseekers;
	}
	public long getTotalRecuriters() {
		return totalRecruiters;
	}
	public void setTotalRecuriters(int totalRecruiters) {
		this.totalRecruiters = totalRecruiters;
	}
	public long getBlockedUsers() {
		return blockedUsers;
	}
	public void setBlockedUsers(int blockedUsers) {
		this.blockedUsers = blockedUsers;
	}
	
	
	
	
	
	
}
