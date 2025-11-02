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

import com.zidioconnection.DTO.PaymentRequestDTO;
import com.zidioconnection.DTO.PaymentResponseDTO;
import com.zidioconnection.Entity.Payment;
import com.zidioconnection.Entity.SubscriptionPlan;
import com.zidioconnection.Repository.PaymentRepository;
import com.zidioconnection.Repository.SubPlanRepository;
import com.zidioconnection.Service.PaymentService;

@RestController
@RequestMapping("/api/payment")


public class PaymentController {

	@Autowired
	private PaymentService payService;

	@Autowired
	private SubPlanRepository subPlanRepo;
	
	@Autowired
	private PaymentRepository payRepo;
	
	
	@PostMapping("/process")
	public ResponseEntity<PaymentResponseDTO>process(@RequestBody PaymentRequestDTO dto){
   return ResponseEntity.ok(payService.processPayment(dto));
	}
	@GetMapping("/plans")
	public ResponseEntity<List<SubscriptionPlan>>getplans(){
		return ResponseEntity.ok(subPlanRepo.findAll());
	}
	
	@PostMapping("/plans")
	public ResponseEntity<SubscriptionPlan>createplan(@RequestBody SubscriptionPlan plan){
		
		return ResponseEntity.ok(subPlanRepo.save(plan));
	}
	
	@GetMapping("/history/{userId}")
	public ResponseEntity<List<Payment>>history(@PathVariable String userId){
		return ResponseEntity.ok(payRepo.findByUserId(userId));
	}
	}

