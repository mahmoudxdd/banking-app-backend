package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.Account;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.repositories.AccountRepository;
import com.amenbank.securebankingapp.repositories.TransactionRepository;
import com.amenbank.securebankingapp.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class AccountServiceImp implements  AccountService {
    @Autowired
    private AccountRepository accountRepository;
    @Autowired
    private UserRepository userRepository;
    @Override
    public Account createAccount(Account account) {
        account.setCreationDate(LocalDateTime.now());
        account.setBalance(BigDecimal.ZERO);
        account.setAccountNumber(generateAccountNumber());
        return accountRepository.save(account);
    }
    private String generateAccountNumber() {
        return "ACC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    @Override
    public Account getAccountById(Long id) {
        return accountRepository.findById(id).orElseThrow(() -> new RuntimeException("Account not found with id: " + id));
    }

    @Override
    public List<Account> getAllAccounts(Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email);
        List<Account> accounts = accountRepository.findByUser(user);
        return accounts;
    }

    @Override
    public Account updateAccount(Account account) {
        return accountRepository.save(account);
    }

    @Override
    public void deleteAccount(Long id) {
        accountRepository.deleteById(id);
    }

}
