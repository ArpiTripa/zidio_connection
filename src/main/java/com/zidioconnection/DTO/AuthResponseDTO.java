package com.zidioconnection.DTO;

public class AuthResponseDTO {
//token and message
	public String token;
	public String message;
	
	public  AuthResponseDTO() {}
	public  AuthResponseDTO(String token,String message) {
		this.token=token;
		this.message=message;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	
	
	
	
}
