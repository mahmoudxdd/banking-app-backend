package com.amenbank.securebankingapp.entities;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter @Setter
@AllArgsConstructor @NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)


public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idUser;
    String email;
    String password;
    Role role;
    boolean isActive;
    LocalDateTime createAt;
    @OneToMany(mappedBy = "user")
    List<Account> accounts;
}
