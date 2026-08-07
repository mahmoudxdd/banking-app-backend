package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.exceptions.InvalidPasswordException;
import com.amenbank.securebankingapp.repositories.UserRepository;
import com.amenbank.securebankingapp.security.PasswdValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@Slf4j
public class UserServiceImp implements UserService {
    @Autowired
    private  PasswordEncoder passwordEncoder;

    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        if (!PasswdValidator.isValid(user.getPassword())) {
            throw new InvalidPasswordException(
                    "Le mot de passe doit contenir au moins 8 caractères, une majuscule, " +
                            "une minuscule, un chiffre et un caractère spécial (@#$%^&+=!)."
            );
        }
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setCreateAt(LocalDateTime.now());
        user.setPasswordLastChanged(LocalDateTime.now());
        return userRepository.save(user);
    }
    @Override
    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow();
    }
    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    @Override
    public User updateUser(Long id, User user) {
        User existing = getUserById(id);
        existing.setEmail(user.getEmail());
        existing.setActive(user.isActive());
        return userRepository.save(existing);
    }
    @Override
    public void deleteUser(Long id) {
        User existing = getUserById(id);
        userRepository.delete(existing);
    }
    @Override
    public Map<String,Object> getCurrentUser(Authentication authentication)
    {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email);

        Map<String, Object> response = new HashMap<>();
        response.put("idUser", user.getIdUser());
        response.put("firstname", user.getFirstname());
        response.put("lastname", user.getLastname());
        response.put("email", user.getEmail());
        response.put("role", user.getRole());

        return  response;
    }

}