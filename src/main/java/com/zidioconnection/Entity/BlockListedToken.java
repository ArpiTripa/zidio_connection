package com.zidioconnection.Entity;

import java.time.LocalDateTime;

import javax.persistence.Column;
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
@Table(name="loggedOut")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BlockListedToken {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	@Column(nullable=false,unique=true,length=500)
	private String token;
	private LocalDateTime loggedOutAt;
   
	public BlockListedToken(String token,LocalDateTime loggedOutAt){ {}
   this.token=token;
   this.loggedOutAt=loggedOutAt;
}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public LocalDateTime getLoggedOutAt() {
		return loggedOutAt;
	}
	public void setLoggedOutAt(LocalDateTime loggedOutAt) {
		this.loggedOutAt = loggedOutAt;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}
	
	}
	



