package com.amenbank.securebankingapp.repositories;

import com.amenbank.securebankingapp.entities.Account;
import com.amenbank.securebankingapp.entities.Transaction;
import com.amenbank.securebankingapp.entities.TransactionStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
    @Query("SELECT t FROM Transaction t WHERE t.sender = :account OR t.receiver = :account ORDER BY t.createAt DESC")
    List<Transaction> findByAccount(@Param("account") Account account);
    List<Transaction> findByStatus(TransactionStatus status);

}
