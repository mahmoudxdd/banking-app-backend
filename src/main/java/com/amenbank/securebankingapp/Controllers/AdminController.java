package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.dto.UserTdo;
import com.amenbank.securebankingapp.entities.Transaction;
import com.amenbank.securebankingapp.services.AdminServiceImp;
import com.amenbank.securebankingapp.services.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/admin")
public class AdminController {
    private  final AdminServiceImp adminServiceImp;
    @GetMapping("/users")
    public ResponseEntity<List<UserTdo>> getAllUsers() {
        return ResponseEntity.ok(adminServiceImp.getAllUsers());
    }

    @PutMapping("/users/{userId}/toggle")
    public ResponseEntity<UserTdo> toggleUserStatus(@PathVariable Long userId) {
        return ResponseEntity.ok(adminServiceImp.toggleUserStatus(userId));
    }

    @GetMapping("/transactions")
    public ResponseEntity<List<Transaction>> getAllTransactions() {
        return ResponseEntity.ok(adminServiceImp.getAllTransactions());
    }

}
