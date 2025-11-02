package com.zidioconnection.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.AdminActionLog;

@Repository
public interface AdminActionRepository extends JpaRepository<AdminActionLog,Long> {
 List<AdminActionLog>findByAdminId(String adminId);
 List<AdminActionLog>findByTargetUserId(String targetUserId);
 
}
