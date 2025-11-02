package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class AdminActionDTO {
   private String adminId;
   private String targetUserId;
   private String action;
public String getAdminId() {
	return adminId;
}
public void setAdminId(String adminId) {
	this.adminId = adminId;
}
public String getTargetUserId() {
	return targetUserId;
}
public void setTargetUserId(String targetUserId) {
	this.targetUserId = targetUserId;
}
public String getAction() {
	return action;
}
public void setAction(String action) {
	this.action = action;
}
   
}
