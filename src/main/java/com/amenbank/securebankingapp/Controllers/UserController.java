package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.services.UserServiceImp;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@AllArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserServiceImp userServiceImp;

    @PostMapping("/addUser")
    public User ajouterUktilisateur(@RequestBody User user)
    {
        return userServiceImp.createUser(user);
    }
    @PutMapping("/update")
    public User modifierUtilisateur(@RequestBody Long id,@RequestBody User user)
    {
        return userServiceImp.updateUser(id ,user);
    }/*
    @GetMapping("/csrf-token")
    public CsrfToken getCsrfToken(@Parameter(hidden = true) CsrfToken csrfToken) {
        return csrfToken;
    }*/


}
