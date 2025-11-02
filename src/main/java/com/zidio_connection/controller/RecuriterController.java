package com.zidio_connection.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.DTO.RecuriterDTO;
import com.zidioconnection.Entity.Recuriter;
import com.zidioconnection.Service.RecuriterService;

@RestController
@RequestMapping("/api/recuriters")
public class RecuriterController {

	@Autowired
	private RecuriterService recuriterService;


	@PostMapping("/profile/{userId}")
	public ResponseEntity<Recuriter> createorUpdate(@PathVariable Long userId, @RequestBody RecuriterDTO dto) {
	    return ResponseEntity.ok(recuriterService.createOrUpdateProfile(userId, dto));
	}

@GetMapping("profile/{userId}")
public ResponseEntity<Recuriter>getRecuriterProfile(@PathVariable Long userId){

return ResponseEntity.ok(recuriterService.getbyUserId(userId));

}
}