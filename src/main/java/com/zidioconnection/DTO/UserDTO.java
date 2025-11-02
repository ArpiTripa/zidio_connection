package com.zidioconnection.DTO;

import com.zidioconnection.Enum.Role;

public class UserDTO {
public String userName;
public String userEmail;
public String password;
public Role role;


public String getUserName() {
	return userName;
}

public void setUserName(String userName) {
	this.userName = userName;
}

public String getUserEmail() {
	return userEmail;
}

public void setUserEmail(String userEmail) {
	this.userEmail = userEmail;
}

public String getPassword() {
	return password;
}

public void setPassword(String password) {
	this.password = password;
}

public Role getRole() {
	return role;
}

public void setRole(Role role) {
	this.role = role;
}

public UserDTO() {}

public UserDTO(String userName,String userEmail,String password,Role role) {
	this.userName=userName;
	this.userEmail=userEmail;
	this.password=password;
	this.role=role;
}








}
