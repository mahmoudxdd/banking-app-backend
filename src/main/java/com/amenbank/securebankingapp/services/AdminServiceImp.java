package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.dto.UserTdo;
import com.amenbank.securebankingapp.entities.Transaction;
import com.amenbank.securebankingapp.entities.TransactionStatus;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.repositories.TransactionRepository;
import com.amenbank.securebankingapp.repositories.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Slf4j
public class AdminServiceImp implements AdminService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private TransactionRepository transactionRepository;
    private UserTdo toDto(User user) {
        return new UserTdo(user.getIdUser(), user.getEmail(), user.getFirstname(), user.getLastname(), user.getRole(), user.isActive(), user.getCreateAt(), user.getPasswordLastChanged());
    }
    @Override
    public List<UserTdo> getAllUsers() {
        return userRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }
   public UserTdo toggleUserStatus(Long userId)
   {
        User user = userRepository.findById(userId).orElse(null);
        if (user.isActive()) {
            user.setActive(false);

        }else  {
            user.setActive(true);
        }
        userRepository.save(user);
        return  toDto(user);
   }

    @Override
   public List<Transaction> getAllTransactions()
    {
        return transactionRepository.findAll();

    }

}
