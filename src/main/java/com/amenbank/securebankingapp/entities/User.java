package com.amenbank.securebankingapp.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idUser;
    String email;
    String firstname;
    String lastname;
    String password;
    @Enumerated(EnumType.STRING)
    Role role;
    boolean active;
    LocalDateTime createAt;
    LocalDateTime passwordLastChanged;
    @OneToMany(mappedBy = "user")
    @JsonIgnore
    List<Account> accounts;

}