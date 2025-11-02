package com.zidioconnection.Entity;

import java.time.LocalDateTime;


import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;


import com.zidioconnection.Enum.PaymentStatus;
import com.zidioconnection.Enum.PaymentType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="payment")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	private String userId;
	private Long planId;
	private Double Amount;
	private String Currrency;
	private PaymentStatus PaymentStatus;
	private PaymentType PaymentType;
	private String TransactionId;
	private LocalDateTime TimeStamp;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		userId = userId;
	}
	public Long getPlanId() {
		return planId;
	}
	public void setPlanId(Long planId) {
		planId = planId;
	}
	public Double getAmount() {
		return Amount;
	}
	public void setAmount(Double amount) {
		Amount = amount;
	}
	public String getCurrrency() {
		return Currrency;
	}
	public void setCurrrency(String currrency) {
		Currrency = currrency;
	}
	public PaymentStatus getPaymentStatus() {
		return PaymentStatus;
	}
	public void setPaymentStatus(PaymentStatus paymentStatus) {
		PaymentStatus = paymentStatus;
	}
	public PaymentType getPaymentType() {
		return PaymentType;
	}
	public void setPaymentType(PaymentType paymentType) {
		PaymentType = paymentType;
	}
	public String getTransactionId() {
		return TransactionId;
	}
	public void setTransactionId(String transactionId) {
		TransactionId = transactionId;
	}
	public LocalDateTime getTimeStamp() {
		return TimeStamp;
	}
	public void setTimeStamp(LocalDateTime timeStamp) {
		TimeStamp = timeStamp;
	}
	
}
