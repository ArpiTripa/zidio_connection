package com.zidioconnection.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.SubscriptionPlan;

@Repository
public interface SubPlanRepository extends JpaRepository<SubscriptionPlan ,Long> {

}
