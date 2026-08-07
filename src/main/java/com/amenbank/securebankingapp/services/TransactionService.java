package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.dto.TransferRequest;
import com.amenbank.securebankingapp.dto.TransferResponse;
import com.amenbank.securebankingapp.entities.Transaction;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface TransactionService {
    TransferResponse initiateTransfer(TransferRequest request, Authentication authentication);
    TransferResponse confirmTransfer(String transferToken, String otp, Authentication authentication);
    List<Transaction> getTransactionsByAccount(Long accountId, Authentication authentication);
}
