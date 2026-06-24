package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.dto.AuthResponse;
import com.amenbank.securebankingapp.dto.LoginDto;
import com.amenbank.securebankingapp.entities.AccountType;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.security.JWTGenerator;
import com.amenbank.securebankingapp.security.JwtAthEntryPoint;
import com.amenbank.securebankingapp.services.UserServiceImp;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final JWTGenerator jwtGenerator;
    private final UserServiceImp userServiceImp;
    private final AuthenticationManager authenticationManager;
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginDto loginDto)
    {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                        loginDto.getEmail(),
                        loginDto.getPassword()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = jwtGenerator.generateToken(authentication);
        return new ResponseEntity<>(new AuthResponse(token), HttpStatus.OK);
    }
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userServiceImp.createUser(user);
    }

}