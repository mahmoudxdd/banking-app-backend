package com.amenbank.securebankingapp.security;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

import java.math.BigDecimal;

@Converter
public class EncryptedBigDecimalConverter
        implements AttributeConverter<BigDecimal, String> {

    private static EncryptionUtil encryptionUtil;

    public static void setEncryptionUtil(
            EncryptionUtil util
    ) {
        encryptionUtil = util;
    }

    @Override
    public String convertToDatabaseColumn(
            BigDecimal attribute
    ) {
        if (attribute == null) {
            return null;
        }

        if (encryptionUtil == null) {
            throw new IllegalStateException(
                    "EncryptionUtil n'est pas initialisé"
            );
        }

        return encryptionUtil.encrypt(
                attribute.toPlainString()
        );
    }

    @Override
    public BigDecimal convertToEntityAttribute(
            String dbData
    ) {
        if (dbData == null) {
            return null;
        }

        if (encryptionUtil == null) {
            throw new IllegalStateException(
                    "EncryptionUtil n'est pas initialisé"
            );
        }

        return new BigDecimal(
                encryptionUtil.decrypt(dbData)
        );
    }
}