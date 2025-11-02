package com.zidioconnection.Service;

import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.zidioconnection.DTO.PaymentRequestDTO;
import com.zidioconnection.DTO.PaymentResponseDTO;
import com.zidioconnection.Entity.Payment;
import com.zidioconnection.Repository.PaymentRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class PaymentService {

	@Autowired
	private PaymentRepository payRepo;
	@Autowired
	private GenerateInvoiceService invoiceService;
	
	public PaymentResponseDTO processPayment(PaymentRequestDTO dto){
		

        Payment pay = new Payment();
        
        pay.setUserId(dto.getUserId());
        pay.setPlanId(dto.getPlanId());
        pay.setAmount(dto.getAmount());
        pay.setCurrrency(dto.getCurrency()); // ✅ fixed spelling
        pay.setPaymentType(dto.getPaymentType());
        pay.setPaymentStatus(dto.getPaymentStatus());
        pay.setTransactionId(UUID.randomUUID().toString());
        pay.setTimeStamp(LocalDateTime.now());
	
        payRepo.save(pay);
        
        byte[]pdfBytes=invoiceService.generateInvoice(pay);
       String filePath="Invoice/Invoice-"+pay.getTransactionId()+".pdf";
        try(FileOutputStream fos = new FileOutputStream(filePath)){
        	fos.write(pdfBytes);
        }catch(Exception e) {
        	throw new RuntimeException("Error saving Invoice PDF" , e);
        }
        RestTemplate restTemplate = new RestTemplate();
        
        String notifyURL= "http://localhost:6666/api/notify/send-invoice";
        restTemplate.postForObject(notifyURL +"?to=user@email.com &cubject=your Invoice&body=please find attached your invoice.&filepath="+filePath,null,String.class);
        
        
        
        PaymentResponseDTO response = new PaymentResponseDTO();
      
        response.setTransactionId(pay.getTransactionId());
        response.setPaymentStatus(pay.getPaymentStatus());
        response.setCurrency(pay.getCurrrency());
        response.setAmount(pay.getAmount());
     

        return response;
    	}
}
