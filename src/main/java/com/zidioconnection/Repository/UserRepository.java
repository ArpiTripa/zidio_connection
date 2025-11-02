package com.zidioconnection.Repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.zidioconnection.Entity.User;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
 Optional<User>findByUserEmail(String userEmail);
Optional<User>findByUserName(String userName);
Optional<User>findByResetToken(String token);

}
