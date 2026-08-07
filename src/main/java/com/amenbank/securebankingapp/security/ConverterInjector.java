package com.amenbank.securebankingapp.security;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ConverterInjector {

    private final EncryptionUtil encryptionUtil;

    @PostConstruct
    public void init() {
        EncryptedBigDecimalConverter.setEncryptionUtil(
                encryptionUtil
        );
    }
}