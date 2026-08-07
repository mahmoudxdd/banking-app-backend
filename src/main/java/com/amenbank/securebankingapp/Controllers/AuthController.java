package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.dto.*;
import com.amenbank.securebankingapp.entities.RefreshToken;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.exceptions.PasswordExpiredException;
import com.amenbank.securebankingapp.repositories.UserRepository;
import com.amenbank.securebankingapp.security.JWTGenerator;
import com.amenbank.securebankingapp.security.PasswdValidator;
import com.amenbank.securebankingapp.services.RefreshTokenService;
import com.amenbank.securebankingapp.services.RefreshTokenServiceImp;
import com.amenbank.securebankingapp.services.UserServiceImp;
import com.amenbank.securebankingapp.services.OtpService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@AllArgsConstructor
@RequestMapping("/auth")
public class AuthController {
    private final JWTGenerator jwtGenerator;
    private final UserServiceImp userServiceImp;
    private final AuthenticationManager authenticationManager;
    private final OtpService otpService;
    private UserRepository userRepository;
    private final RefreshTokenServiceImp refreshTokenServiceImp;
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginDto.getEmail(),
                        loginDto.getPassword()));

        SecurityContextHolder.getContext().setAuthentication(authentication);
        User user = userRepository.findByEmail(loginDto.getEmail());
        if (user == null) {
            throw new RuntimeException("user not found");
        }
        if (PasswdValidator.isExpired(user.getPasswordLastChanged())) {
            throw new PasswordExpiredException(
                    "password expired"
            );
        }
        otpService.generateAndSendOtp(loginDto.getEmail(),"LOGIN");
        return new ResponseEntity<>(
                new LoginResponse(true, "Code OTP is being sent to your email"),
                HttpStatus.OK
        );
    }
    @PostMapping("/verify-otp")
    public ResponseEntity<AuthResponse> verifyOtp(@RequestBody OtpVerifyDto otpVerifyDto) {
        boolean isValid = otpService.verifyOtp(otpVerifyDto.getEmail(), otpVerifyDto.getOtp(),"LOGIN");
        if (!isValid) {
            throw new RuntimeException("Code OTP invalide ou expiré");
        }

        User user = userRepository.findByEmail(otpVerifyDto.getEmail());
        if (user == null) {
            throw new RuntimeException("user not found");
        }
        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.getEmail(), null,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );

        String accessToken = jwtGenerator.generateToken(authentication);
        RefreshToken refreshToken = refreshTokenServiceImp.createRefreshToken(user);

        return ResponseEntity.ok(new AuthResponse(accessToken, refreshToken.getToken()));
    }
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userServiceImp.createUser(user);
    }
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refresh(@RequestBody RefreshRequest request) {
        RefreshToken refreshToken = refreshTokenServiceImp.verifyAndGet(request.getRefreshToken());
        User user = refreshToken.getUser();

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                user.getEmail(), null,
                List.of(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
        String newAccessToken = jwtGenerator.generateToken(authentication);
        return ResponseEntity.ok(new AuthResponse(newAccessToken, refreshToken.getToken()));
    }
    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(@RequestBody RefreshRequest request) {
        refreshTokenServiceImp.deleteByEmail(refreshTokenServiceImp.verifyAndGet(request.getRefreshToken()).getUser().getEmail());
        SecurityContextHolder.clearContext();
        return ResponseEntity.ok(Map.of("message", "Déconnexion réussie"));
    }
    @GetMapping("/me")
    public ResponseEntity<Map<String, Object>> getCurrentUser(
            Authentication authentication
    ) {
        Map<String, Object> user = userServiceImp.getCurrentUser(authentication);

        return ResponseEntity.ok(user);
    }

}