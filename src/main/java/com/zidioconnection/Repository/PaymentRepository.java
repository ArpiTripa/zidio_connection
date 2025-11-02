package com.zidioconnection.Repository;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.Payment;

@Repository
public interface PaymentRepository extends JpaRepository<Payment,Long> {
List<Payment>findByUserId(String userId);
}
