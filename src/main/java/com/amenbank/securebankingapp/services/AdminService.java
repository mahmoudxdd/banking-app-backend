package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.dto.UserTdo;
import com.amenbank.securebankingapp.entities.Transaction;

import java.util.List;

public interface AdminService {
    List<UserTdo> getAllUsers();
    UserTdo toggleUserStatus(Long userId);
    List<Transaction> getAllTransactions();

}
