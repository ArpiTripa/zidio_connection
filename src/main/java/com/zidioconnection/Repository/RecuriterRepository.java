package com.zidioconnection.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.Recuriter;

@Repository
public interface RecuriterRepository extends JpaRepository<Recuriter,Long>{
Optional<Recuriter>findByUserId(long userId);
Optional<Recuriter>findByEmail(String email);


}


