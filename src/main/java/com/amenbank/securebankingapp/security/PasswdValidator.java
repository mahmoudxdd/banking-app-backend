package com.amenbank.securebankingapp.security;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

public class PasswdValidator {
    private static final String PASSWORD_PATTERN = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!]).{8,}$";
    private static final long PASSWORD_VALIDITY_DAYS = 90;

    public static boolean isValid(String password) {
        return password != null && password.matches(PASSWORD_PATTERN);
    }
    public static boolean isExpired(LocalDateTime passwordLastChanged) {
        if (passwordLastChanged == null) {
            return false;
        }
        long daysSinceChange = ChronoUnit.DAYS.between(passwordLastChanged, LocalDateTime.now());
        return daysSinceChange > PASSWORD_VALIDITY_DAYS;
    }
}
