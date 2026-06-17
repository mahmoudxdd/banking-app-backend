package com.amenbank.securebankingapp.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idAccount;
    String accountNumber;
    BigDecimal balance;
    LocalDateTime creationDate;
    AccountType type;
    @ManyToOne(cascade = CascadeType.ALL)
    User user;
    @OneToMany(mappedBy = "sender")
    List<Transaction> outgoingTransactions;
    @OneToMany(mappedBy = "receiver")
    List<Transaction> incomingTransactions;

}
