package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.entities.Account;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.repositories.AccountRepository;
import com.amenbank.securebankingapp.repositories.UserRepository;
import com.amenbank.securebankingapp.services.AccountService;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("/account")
public class AccountController {
    private final AccountService accountService;

    @GetMapping("/my-accounts")
    public List<Account>  getMyAccounts(Authentication authentication) {
        return accountService.getAllAccounts(authentication);
    }


}
