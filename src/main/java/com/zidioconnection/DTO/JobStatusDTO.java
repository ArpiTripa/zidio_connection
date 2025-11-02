package com.zidioconnection.DTO;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder

public class JobStatusDTO {

	private int  totaljobs;
	private  int internships;
	private int  fulltimes;
	private int   contractual;
	private int  partTime;
	private int  freelance;
	
	public int getTotaljobs() {
		return totaljobs;
	}
	public void setTotaljobs(int totaljobs) {
		this.totaljobs = totaljobs;
	}
	public int getInternships() {
		return internships;
	}
	public void setInternships(int internships) {
		this.internships = internships;
	}
	public int getFulltimes() {
		return fulltimes;
	}
	public void setFulltimes(int fulltimes) {
		this.fulltimes = fulltimes;
	}
	public int getContractual() {
		return contractual;
	}
	public void setContractual(int contractual) {
		this.contractual = contractual;
	}
	public int getPartTime() {
		return partTime;
	}
	public void setPartTime(int partTime) {
		this.partTime = partTime;
	}
	public int getFreelance() {
		return freelance;
	}
	public void setFreelance(int freelance) {
		this.freelance = freelance;
	}
	
	
	
}
