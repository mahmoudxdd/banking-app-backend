package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.dto.OtpVerifyTransferDto;
import com.amenbank.securebankingapp.dto.TransferRequest;
import com.amenbank.securebankingapp.dto.TransferResponse;
import com.amenbank.securebankingapp.entities.Transaction;
import com.amenbank.securebankingapp.services.TransactionServiceImp;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/transaction")
public class TransactionController {

    private final TransactionServiceImp transactionService;

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<Transaction>> getTransactions(
            @PathVariable Long accountId,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                transactionService.getTransactionsByAccount(
                        accountId,
                        authentication
                )
        );
    }

    @PostMapping("/transfer/initiate")
    public ResponseEntity<TransferResponse> initiateTransfer(
            @RequestBody TransferRequest request,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                transactionService.initiateTransfer(
                        request,
                        authentication
                )
        );
    }

    @PostMapping("/transfer/confirm")
    public ResponseEntity<TransferResponse> confirmTransfer(
            @RequestBody OtpVerifyTransferDto dto,
            Authentication authentication
    ) {
        return ResponseEntity.ok(
                transactionService.confirmTransfer(
                        dto.getTransferToken(),
                        dto.getOtp(),
                        authentication
                )
        );
    }
}