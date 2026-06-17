package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.services.TransactionServiceImp;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/transaction")
public class TransactionController {
    private final TransactionServiceImp transactionService;
}
