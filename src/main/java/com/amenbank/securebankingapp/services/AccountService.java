package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.Account;
import org.springframework.security.core.Authentication;

import java.util.List;

public interface AccountService {
    Account createAccount(Account account);
    Account getAccountById(Long id);
    List<Account> getAllAccounts(Authentication authentication);
    Account updateAccount(Account account);
    void deleteAccount(Long id);

}
