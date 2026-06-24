package com.amenbank.securebankingapp.security;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SecurityConstants {

    public static String JWT_SECRET;
    public static long JWT_EXPIRATION;

    @Value("${JWT_SECRET}")
    private String jwtSecret;

    @Value("${JWT_EXPIRATION}")
    private long jwtExpiration;

    @PostConstruct
    public void init() {
        JWT_SECRET = jwtSecret;
        JWT_EXPIRATION = jwtExpiration;
    }
}
