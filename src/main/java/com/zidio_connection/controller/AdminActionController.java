package com.zidio_connection.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.DTO.AdminActionDTO;
import com.zidioconnection.Entity.AdminActionLog;
import com.zidioconnection.Service.AdminActionService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/admins")
@RequiredArgsConstructor
public class AdminActionController {

	@Autowired
	private AdminActionService adminService;
	
	@PostMapping("/action")
	public ResponseEntity<AdminActionLog>perform(@RequestBody AdminActionDTO dto){
		return ResponseEntity.ok(adminService.performanceAction(dto));
	}
	@GetMapping("/logs/admin/{adminId")
	public ResponseEntity<List<AdminActionLog>>logsByAdmin(@PathVariable String adminId){
		return ResponseEntity.ok(adminService.getActionsAdmin(adminId));
		
	}
	@GetMapping("/logs/user/{userId}")
	public ResponseEntity<List<AdminActionLog>>logsByUser(@PathVariable  String userId){
		return ResponseEntity.ok(adminService.getActionByUser(userId));
	}
}
