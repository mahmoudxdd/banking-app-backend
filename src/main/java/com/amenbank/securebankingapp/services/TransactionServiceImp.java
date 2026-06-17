package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.Transaction;
import com.amenbank.securebankingapp.repositories.TransactionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class TransactionServiceImp implements  TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    public Transaction createTransaction(Transaction transaction)
    {
        return  transactionRepository.save(transaction);
    }
    public Transaction getTransactionById(Long id)
    {
        return transactionRepository.findById(id).get();
    }
    public     List<Transaction> getAllTransactions()
    {
        return  transactionRepository.findAll();
    }
    public Transaction updateTransaction(Long id, Transaction transaction)
    {
        return   transactionRepository.save(transaction);
    }
    public void deleteTransaction(Long id)
    {
        transactionRepository.deleteById(id);
    }
}
