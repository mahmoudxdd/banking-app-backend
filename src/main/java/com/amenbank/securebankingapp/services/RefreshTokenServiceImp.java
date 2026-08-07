package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.RefreshToken;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.repositories.RefreshTokenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class RefreshTokenServiceImp implements  RefreshTokenService {
    @Autowired
    private RefreshTokenRepository refreshTokenRepository;
    private static final long REFRESH_TOKEN_VALIDITY_DAYS = 7;
    @Override

    public RefreshToken createRefreshToken(User user) {
        refreshTokenRepository.deleteByUser_Email(user.getEmail());

        RefreshToken refreshToken = new RefreshToken();
        refreshToken.setUser(user);
        refreshToken.setToken(UUID.randomUUID().toString());
        refreshToken.setExpiryDate(LocalDateTime.now().plusDays(REFRESH_TOKEN_VALIDITY_DAYS));

        return refreshTokenRepository.save(refreshToken);
    }
    @Override
    public RefreshToken verifyAndGet(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByToken(token)
                .orElseThrow(() -> new RuntimeException("Refresh token invalid"));

        if (refreshToken.getExpiryDate().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new RuntimeException("Refresh token expired, try to connect again");
        }
        return refreshToken;
    }
    @Override
    public void deleteByEmail(String email) {
        refreshTokenRepository.deleteByUser_Email(email);
    }
}
