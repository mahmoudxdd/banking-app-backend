package com.amenbank.securebankingapp.repositories;

import com.amenbank.securebankingapp.entities.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account,Long> {
}
