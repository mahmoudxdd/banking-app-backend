package com.amenbank.securebankingapp.dto;

import com.amenbank.securebankingapp.entities.Role;
import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserTdo {
    Long idUser;
    String email;
    String firstname;
    String lastname;
    Role role;
    boolean active;
    LocalDateTime createAt;
    LocalDateTime passwordLastChanged;

}
