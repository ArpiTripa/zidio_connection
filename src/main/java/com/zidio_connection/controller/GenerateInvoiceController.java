package com.zidio_connection.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zidioconnection.Entity.Payment;
import com.zidioconnection.Repository.PaymentRepository;
import com.zidioconnection.Service.GenerateInvoiceService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/invoice")
@RequiredArgsConstructor
public class GenerateInvoiceController {

	
	@Autowired
	private GenerateInvoiceService generateInvoice;
	@Autowired
	private PaymentRepository payRepo;
	
	@GetMapping("/invoice/{paymentId}")
	public ResponseEntity<byte[]> downloadInvoice(@PathVariable Long paymentId){
		
		Payment pay = payRepo.findById(paymentId).orElseThrow(()-> new RuntimeException("payment not found"));
	
		byte[] pdfbytes = generateInvoice.generateInvoice(pay);
		
		return ResponseEntity.ok()
				.header("Content-Disposition", "Attatchment; fileName-invoice-" + pay.getTransactionId()+ "pdf")
				.contentType(org.springframework.http.MediaType.APPLICATION_PDF)
				.body(pdfbytes);
				
	
	}
		
	
	
}
