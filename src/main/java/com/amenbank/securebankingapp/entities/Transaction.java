package com.amenbank.securebankingapp.entities;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)

public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long idTransaction;
    BigDecimal amount;
    TransactionStatus status;
    LocalDateTime createAt;
    @ManyToOne(cascade = CascadeType.ALL)
    Account sender;
    @ManyToOne(cascade = CascadeType.ALL)
    Account receiver;
}
