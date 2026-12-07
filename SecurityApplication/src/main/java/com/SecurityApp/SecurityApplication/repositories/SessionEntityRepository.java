package com.SecurityApp.SecurityApplication.repositories;

import com.SecurityApp.SecurityApplication.entities.SessionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SessionEntityRepository extends JpaRepository<SessionEntity, Long> {
    Optional<SessionEntity> findByUserId(Long userId);

    boolean existsByUserIdAndToken(Long userId, String token);
}
