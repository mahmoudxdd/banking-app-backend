package com.amenbank.securebankingapp.repositories;

import com.amenbank.securebankingapp.entities.RefreshToken;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;

import java.util.Optional;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken, Long> {
    Optional<RefreshToken> findByToken(String token);
    @Transactional  // ← ajoute ça
    @Modifying
    void deleteByUser_Email(String email);
}
