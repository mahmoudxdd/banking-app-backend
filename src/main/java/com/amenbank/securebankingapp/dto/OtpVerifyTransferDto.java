package com.amenbank.securebankingapp.dto;

import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class OtpVerifyTransferDto {
    private String transferToken;
    private String otp;
}
