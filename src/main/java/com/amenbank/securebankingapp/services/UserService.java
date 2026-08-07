package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.User;
import org.springframework.security.core.Authentication;

import java.util.List;
import java.util.Map;

public interface UserService {
    User createUser(User user);
    User getUserById(Long id);
    List<User> getAllUsers();
    User updateUser(Long id, User user);
    void deleteUser(Long id);
    Map<String,Object> getCurrentUser(Authentication authentication);
}
