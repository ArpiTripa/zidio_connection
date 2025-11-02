package com.zidio_connection.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.DTO.UserDTO;
import com.zidioconnection.Entity.User;
import com.zidioconnection.Service.AuthService;

@RestController
@RequestMapping("api/auth")
public class AuthController {

	
	@Autowired
	private AuthService authService;
	
	@PostMapping("/register")
	public ResponseEntity<User>register(@RequestBody UserDTO dto){
		return ResponseEntity.ok(authService.register(dto));
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<User>login(@RequestParam String userName,@RequestParam String password ){
	return ResponseEntity.ok(authService.login(userName, password));
	}
}
