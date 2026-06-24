package com.amenbank.securebankingapp.repositories;

import com.amenbank.securebankingapp.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {
    User findByEmail(String email);
}
