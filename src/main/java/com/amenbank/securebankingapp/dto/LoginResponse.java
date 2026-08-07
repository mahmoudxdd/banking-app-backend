package com.amenbank.securebankingapp.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LoginResponse {

        private boolean otpRequired;
        private String message;

}
