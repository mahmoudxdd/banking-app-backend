package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.RefreshToken;
import com.amenbank.securebankingapp.entities.User;

public interface RefreshTokenService {
    public RefreshToken createRefreshToken(User user);

    public RefreshToken verifyAndGet(String token);

    public void deleteByEmail(String email);
}
