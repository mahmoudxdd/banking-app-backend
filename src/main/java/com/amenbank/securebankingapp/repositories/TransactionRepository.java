package com.amenbank.securebankingapp.repositories;

import com.amenbank.securebankingapp.entities.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction,Long> {
}
