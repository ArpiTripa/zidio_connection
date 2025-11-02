package com.zidioconnection.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidioconnection.DTO.RecuriterDTO;
import com.zidioconnection.Entity.Recuriter;
import com.zidioconnection.Repository.RecuriterRepository;

@Service
public class RecuriterService {

	@Autowired
	private RecuriterRepository  recuriterRepo;

	public Recuriter createOrUpdateProfile(Long userId,RecuriterDTO dto) {
		Recuriter recuriter=new Recuriter();
		recuriter.setUserid(userId);
		recuriter.setEmail(dto.email);
		recuriter.setContactnumber(dto.contactNumber);
		recuriter.setCompanyName(dto.companyName);
		recuriter.setWebsite(dto.website);

		return recuriterRepo.save(recuriter);
		
		
	}

public Recuriter getbyUserId(Long userId) {
	return recuriterRepo.findByUserId(userId).orElseThrow(()->new RuntimeException("Recuriter not found"));
}

}