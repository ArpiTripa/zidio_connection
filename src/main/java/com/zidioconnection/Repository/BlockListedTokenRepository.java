package com.zidioconnection.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.BlockListedToken;

@Repository

public interface BlockListedTokenRepository extends JpaRepository<BlockListedToken,Long> {
boolean existByToken(String token);
}
