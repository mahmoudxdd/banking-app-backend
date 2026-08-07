package com.amenbank.securebankingapp.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

@Component
public class EncryptionUtil {

    @Value("${encryption.secret}")
    private String secret;

    private static final String ALGORITHM = "AES";

    public String encrypt(String data) {
        if (data == null) {
            return null;
        }

        try {
            SecretKeySpec key = createKey();

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, key);

            byte[] encryptedData = cipher.doFinal(
                    data.getBytes(StandardCharsets.UTF_8)
            );

            return Base64.getEncoder()
                    .encodeToString(encryptedData);

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur de chiffrement",
                    e
            );
        }
    }

    public String decrypt(String encryptedData) {
        if (encryptedData == null) {
            return null;
        }

        try {
            SecretKeySpec key = createKey();

            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, key);

            byte[] decodedData = Base64.getDecoder()
                    .decode(encryptedData);

            byte[] decryptedData =
                    cipher.doFinal(decodedData);

            return new String(
                    decryptedData,
                    StandardCharsets.UTF_8
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur de déchiffrement",
                    e
            );
        }
    }

    private SecretKeySpec createKey() {
        try {
            MessageDigest digest =
                    MessageDigest.getInstance("SHA-256");

            byte[] keyBytes = digest.digest(
                    secret.getBytes(StandardCharsets.UTF_8)
            );

            return new SecretKeySpec(
                    keyBytes,
                    ALGORITHM
            );

        } catch (Exception e) {
            throw new RuntimeException(
                    "Erreur lors de la création de la clé AES",
                    e
            );
        }
    }
}