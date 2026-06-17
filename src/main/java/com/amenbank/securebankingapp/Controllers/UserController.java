package com.amenbank.securebankingapp.Controllers;

import com.amenbank.securebankingapp.services.UserServiceImp;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
@RequestMapping("/user")
public class UserController {
    private final UserServiceImp userServiceImp;
}
