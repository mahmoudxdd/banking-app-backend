package com.amenbank.securebankingapp.services;

import com.amenbank.securebankingapp.dto.TransferRequest;
import com.amenbank.securebankingapp.dto.TransferResponse;
import com.amenbank.securebankingapp.entities.Account;
import com.amenbank.securebankingapp.entities.Transaction;
import com.amenbank.securebankingapp.entities.TransactionStatus;
import com.amenbank.securebankingapp.entities.User;
import com.amenbank.securebankingapp.repositories.AccountRepository;
import com.amenbank.securebankingapp.repositories.TransactionRepository;
import com.amenbank.securebankingapp.repositories.UserRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
@Slf4j
public class TransactionServiceImp implements  TransactionService {
    @Autowired
    private TransactionRepository transactionRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private AccountRepository accountRepository;
    private final Map<String, TransferRequest> pendingTransfers = new ConcurrentHashMap<>();
    private final Map<String, String> pendingTransferEmails = new ConcurrentHashMap<>();
    @Autowired
    private OtpService otpService;
    @Override
    public List<Transaction> getTransactionsByAccount(Long accountId, Authentication authentication) {
        String email = authentication.getName();

        User user = userRepository.findByEmail(email);
        Account account = accountRepository.findById(accountId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte non trouvé"));
        if (!account.getUser().getIdUser().equals(user.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Accès refusé à ce compte");
        }

        return transactionRepository.findByAccount(account);
    }
    @Override
    public TransferResponse initiateTransfer(TransferRequest request, Authentication authentication) {
        String email = authentication.getName();
        User user = userRepository.findByEmail(email);
        Account source = accountRepository.findByAccountNumber(request.getSourceAccountNumber()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte source non trouvé"));
        if (!source.getUser().getIdUser().equals(user.getIdUser())) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Ce compte ne vous appartient pas");
        }
        if (request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le montant doit être supérieur à 0");
        }
        if (source.getBalance().compareTo(request.getAmount()) < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Solde insuffisant");
        }
        accountRepository.findByAccountNumber(request.getDestinationAccountNumber())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Compte destination non trouvé"));
        if (request.getSourceAccountNumber().equals(request.getDestinationAccountNumber()))
        {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Compte source et destination identiques");
        }
        String transferToken = UUID.randomUUID().toString();
        pendingTransfers.put(transferToken, request);
        pendingTransferEmails.put(transferToken, email);
        otpService.generateAndSendOtp(email,  "TRANSFER");
        log.info("Virement initié par {} : {} → {} montant {}",
                email,
                request.getSourceAccountNumber(),
                request.getDestinationAccountNumber(),
                request.getAmount());
        return new TransferResponse("Code OTP envoyé pour confirmer le virement", "PENDING", transferToken);
    }
    @Override
    @Transactional
    public TransferResponse confirmTransfer(String transferToken, String otp, Authentication authentication)
    {
        String email = authentication.getName();
        String tokenEmail = pendingTransferEmails.get(transferToken);
        if (tokenEmail == null || !tokenEmail.equals(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Token de virement invalide");
        }
        TransferRequest request = pendingTransfers.get(transferToken);
        if (request == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Virement non trouvé ou expiré");
        }
        boolean otpValid = otpService.verifyOtp(email, otp, "TRANSFER");
        if (!otpValid) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Code OTP invalide ou expiré");
        }
        Account source = accountRepository.findByAccountNumber(request.getSourceAccountNumber()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte source non trouvé"));
        Account destination = accountRepository.findByAccountNumber(request.getDestinationAccountNumber()).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte destination non trouvé"));
        if (source.getAccountNumber().equals(destination.getAccountNumber())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le compte source et le compte destination doivent être différents");
        }
        if (!source.getUser().getEmail().equals(email)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Ce compte source ne vous appartient pas");
        }
        BigDecimal amount = request.getAmount();
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le montant doit être supérieur à zéro");
        }
        if (source.getBalance().compareTo(amount) < 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Solde insuffisant");
        }
        TransactionStatus status = TransactionStatus.COMPLETED;
        source.setBalance(source.getBalance().subtract(amount));
        destination.setBalance(destination.getBalance().add(amount));
        accountRepository.save(source);
        accountRepository.save(destination);
        Transaction transaction = new Transaction();
        transaction.setSender(source);
        transaction.setReceiver(destination);
        transaction.setAmount(amount);
        transaction.setStatus(status);
        transaction.setCreateAt(LocalDateTime.now());
        Transaction savedTransaction = transactionRepository.save(transaction);
        pendingTransfers.remove(transferToken);
        pendingTransferEmails.remove(transferToken);
        log.info("vrement confirme : {} -> {} | montant {} | statut {}", source.getAccountNumber(), destination.getAccountNumber(), amount, status);
        return new TransferResponse("Virement effectué avec succès", status.name(), String.valueOf(savedTransaction.getIdTransaction()));
    }
}
