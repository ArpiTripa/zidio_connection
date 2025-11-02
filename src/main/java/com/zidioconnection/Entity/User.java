package com.zidioconnection.Entity;



import java.time.LocalDateTime;

import javax.persistence.*;

import com.zidioconnection.Enum.Role; 

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String userName;

    @Column(unique = true) 
    private String userEmail;

    private String password;
    private Role role;
    private String resetToken;
    private LocalDateTime resetTokenExpire;
    
    
    
    public LocalDateTime getResetTokenExpire() {
		return resetTokenExpire;
	}
	public void setResetTokenExpire(LocalDateTime resetTokenExpire) {
		this.resetTokenExpire = resetTokenExpire;
	}
	public String getResetToken() {
		return resetToken;
	}
	public void setResetToken(String resetToken) {
		this.resetToken = resetToken;
	}
	private boolean active=true;
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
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
	public boolean isActive() {
		return active;
	}
	public void setActive(boolean active) {
		this.active = active;
	}
}
