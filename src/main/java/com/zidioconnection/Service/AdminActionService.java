package com.zidioconnection.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.zidioconnection.DTO.AdminActionDTO;
import com.zidioconnection.Entity.AdminActionLog;
import com.zidioconnection.Repository.AdminActionRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class AdminActionService {

	@Autowired
	private AdminActionRepository adminActionRepo;

public AdminActionLog performanceAction(AdminActionDTO dto) {
	AdminActionLog admin= new AdminActionLog();
	
	admin.setAdminId(dto.getAdminId());
	admin.setTargetUserId(dto.getTargetUserId());
	admin.setAction(dto.getAction());
	admin.setTimeStamp(LocalDateTime.now());
	
	return adminActionRepo.save(admin);
}

public List<AdminActionLog>getActionsAdmin(String adminId){
	return adminActionRepo.findByAdminId(adminId);
}
	public List<AdminActionLog>getActionByUser(String targetUserId){
		return  adminActionRepo.findByTargetUserId(targetUserId);
	}
}
	



