package com.zidio_connection.controller;

import java.io.File;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.DTO.EmailRequestDTO;
import com.zidioconnection.Service.EmailService;

import lombok.RequiredArgsConstructor;

@SuppressWarnings("deprecation")
@RestController
@RequestMapping("/notification")
@RequiredArgsConstructor

public class NotificationController {

	
	@Autowired
	private EmailService EmailService;
	
	
	@PostMapping("/send")
	public ResponseEntity<String>send(@RequestBody EmailRequestDTO dto,@RequestParam String filePath){
	    EmailService.sendEmail(dto);
		return ResponseEntity.ok("EmailSent Sucesfully");
	}
	
	@PostMapping("/send-Invoice")
	public ResponseEntity<String> sendInvoice(
	        @RequestBody EmailRequestDTO dto,
	        @RequestParam String filePath) throws IOException {

	    EmailService.sendEmailWithAttachmentFile(dto, new File(filePath));
	    return ResponseEntity.ok("Invoice Email sent successfully");
	}
}


