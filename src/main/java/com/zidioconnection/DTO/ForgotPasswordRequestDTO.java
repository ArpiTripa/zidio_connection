package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ForgotPasswordRequestDTO {

	private String userEmail;
	
	public String getUserEmail() {
		return userEmail;
		
	}
	
	public void setUserEmail(String userEmail) {
		this.userEmail=userEmail;
	}
	
	
}
