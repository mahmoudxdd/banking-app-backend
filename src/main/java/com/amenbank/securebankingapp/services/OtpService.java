package com.amenbank.securebankingapp.services;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.concurrent.ConcurrentHashMap;

@Service
@RequiredArgsConstructor
public class OtpService {

    private final JavaMailSender mailSender;

    @Value("${otp.expiration}")
    private long otpExpiration;

    private final ConcurrentHashMap<String, OtpEntry> otpStore =
            new ConcurrentHashMap<>();

    private record OtpEntry(
            String code,
            long expiryTime
    ) {
    }

    public void generateAndSendOtp(
            String email,
            String purpose
    ) {
        String key = buildKey(email, purpose);
        String otp = generateOtpCode();

        long expiryTime =
                System.currentTimeMillis() + otpExpiration;

        otpStore.put(
                key,
                new OtpEntry(otp, expiryTime)
        );

        System.out.println("===== GENERATE OTP =====");
        System.out.println("Clé : [" + key + "]");
        System.out.println("OTP : [" + otp + "]");
        System.out.println(
                "Clés disponibles : " + otpStore.keySet()
        );

        sendOtpEmail(email, otp);
    }

    public boolean verifyOtp(
            String email,
            String otpCode,
            String purpose
    ) {
        String key = buildKey(email, purpose);

        OtpEntry entry = otpStore.get(key);

        System.out.println("===== VERIFY OTP =====");
        System.out.println("Clé : [" + key + "]");
        System.out.println(
                "OTP stocké : [" +
                        (entry == null ? "NULL" : entry.code()) +
                        "]"
        );
        System.out.println("OTP reçu : [" + otpCode + "]");

        if (entry == null) {
            return false;
        }

        if (System.currentTimeMillis() > entry.expiryTime()) {
            otpStore.remove(key);
            return false;
        }

        String cleanedOtp =
                otpCode == null ? "" : otpCode.trim();

        return entry.code().equals(cleanedOtp);
    }

    public void removeOtp(
            String email,
            String purpose
    ) {
        String key = buildKey(email, purpose);
        otpStore.remove(key);
    }

    private String buildKey(
            String email,
            String purpose
    ) {
        return email.toLowerCase().trim()
                + ":"
                + purpose.toUpperCase().trim();
    }

    private String generateOtpCode() {
        SecureRandom random = new SecureRandom();

        int code =
                100000 + random.nextInt(900000);

        return String.valueOf(code);
    }

    private void sendOtpEmail(
            String email,
            String otp
    ) {
        SimpleMailMessage message =
                new SimpleMailMessage();

        message.setTo(email);

        message.setSubject(
                "Code de vérification - AMEN BANK"
        );

        message.setText(
                "Votre code de vérification est : "
                        + otp
                        + "\n\nCe code expire dans 5 minutes."
                        + " Ne le partagez avec personne."
        );

        mailSender.send(message);
    }
}