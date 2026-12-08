package com.infnet.jwt.repositories;

import com.infnet.jwt.entities.UserEntitiy;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntitiy, Long> {
    Optional<UserEntitiy> findByUsername(String username);
}
