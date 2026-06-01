package com.dunnas.test.transaction.service;

import com.dunnas.test.account.entity.Account;
import com.dunnas.test.account.repository.AccountRepository;
import com.dunnas.test.common.enums.TransactionStatus;
import com.dunnas.test.common.enums.TransactionType;
import com.dunnas.test.integration.dto.AuthorizerRequest;
import com.dunnas.test.integration.dto.AuthorizerResponse;
import com.dunnas.test.integration.service.AuthorizerService;
import com.dunnas.test.kafka.dto.TransactionEvent;
import com.dunnas.test.kafka.producer.TransactionProducer;
import com.dunnas.test.transaction.dto.CreatePixTransactionRequest;
import com.dunnas.test.transaction.dto.CreateTransactionRequest;
import com.dunnas.test.transaction.dto.PixTransactionResponse;
import com.dunnas.test.transaction.dto.TransactionResponse;
import com.dunnas.test.transaction.entity.Transaction;
import com.dunnas.test.transaction.repository.TransactionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Transactional
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;
    private final AuthorizerService authorizerService;
    private final TransactionProducer transactionProducer;

    public TransactionResponse transfer(
            CreateTransactionRequest request) {

        Account sender = accountRepository.findById(
                        request.getSenderAccountId())
                .orElseThrow(() ->
                        new RuntimeException("Sender account not found"));

        Account receiver = accountRepository.findById(
                        request.getReceiverAccountId())
                .orElseThrow(() ->
                        new RuntimeException("Receiver account not found"));

        Transaction transaction = executeTransfer(
                sender,
                receiver,
                request.getAmount(),
                TransactionType.INTERNAL_TRANSFER
        );

        return mapToResponse(transaction);
    }

    public PixTransactionResponse transferByPix(
            CreatePixTransactionRequest request) {

        Account sender = accountRepository.findByPixKey(
                        request.getSenderPixKey())
                .orElseThrow(() ->
                        new RuntimeException("Sender PIX key not found"));

        Account receiver = accountRepository.findByPixKey(
                        request.getReceiverPixKey())
                .orElseThrow(() ->
                        new RuntimeException("Receiver PIX key not found"));

        Transaction transaction = executeTransfer(
                sender,
                receiver,
                request.getAmount(),
                TransactionType.PIX
        );

        return mapToPixResponse(
                transaction,
                request.getSenderPixKey(),
                request.getReceiverPixKey()
        );
    }

    private Transaction executeTransfer(
            Account sender,
            Account receiver,
            BigDecimal amount,
            TransactionType type) {

        validateAccounts(sender, receiver);
        validateBalance(sender, amount);

        Transaction transaction = new Transaction();
        transaction.setSenderAccount(sender);
        transaction.setReceiverAccount(receiver);
        transaction.setAmount(amount);
        transaction.setType(type);
        transaction.setStatus(TransactionStatus.PENDING);

        transaction = transactionRepository.save(transaction);
        transactionProducer.publish(
                TransactionEvent.builder()
                        .transactionId(transaction.getId())
                        .senderAccountId(sender.getId())
                        .receiverAccountId(receiver.getId())
                        .amount(transaction.getAmount())
                        .type(transaction.getType().name())
                        .status(transaction.getStatus().name())
                        .createdAt(transaction.getCreatedAt())
                        .build()
        );

        AuthorizerRequest authorizerRequest =
                AuthorizerRequest.builder()
                        .transactionId(transaction.getId())
                        .payerId(
                                Math.abs(sender.getId().hashCode()) + 0L
                        )
                        .payeeId(
                                Math.abs(receiver.getId().hashCode()) + 0L
                        )
                        .amount(amount)
                        .build();

        AuthorizerResponse authorizerResponse =
                authorizerService.authorize(authorizerRequest);

        if (!authorizerResponse.isAuthorized()) {

            transaction.setStatus(TransactionStatus.REJECTED);

            transactionRepository.save(transaction);

            throw new RuntimeException(
                    authorizerResponse.getReason() != null
                            ? authorizerResponse.getReason()
                            : authorizerResponse.getMessage()
            );
        }

        sender.setBalance(
                sender.getBalance().subtract(amount)
        );

        receiver.setBalance(
                receiver.getBalance().add(amount)
        );

        accountRepository.save(sender);
        accountRepository.save(receiver);
        transactionProducer.publish(
                TransactionEvent.builder()
                        .transactionId(transaction.getId())
                        .senderAccountId(sender.getId())
                        .receiverAccountId(receiver.getId())
                        .amount(transaction.getAmount())
                        .type(transaction.getType().name())
                        .status(transaction.getStatus().name())
                        .createdAt(transaction.getCreatedAt())
                        .build()
        );

        transaction.setStatus(TransactionStatus.APPROVED);
        transaction.setAuthorizationId(
                authorizerResponse.getAuthorizationId()
        );

        return transactionRepository.save(transaction);
    }

    private void validateAccounts(
            Account sender,
            Account receiver) {

        if (!Boolean.TRUE.equals(sender.getActive())) {
            throw new RuntimeException(
                    "Sender account is inactive"
            );
        }

        if (!Boolean.TRUE.equals(receiver.getActive())) {
            throw new RuntimeException(
                    "Receiver account is inactive"
            );
        }
    }

    private void validateBalance(
            Account sender,
            BigDecimal amount) {

        if (sender.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException(
                    "Insufficient balance"
            );
        }
    }

    private TransactionResponse mapToResponse(
            Transaction transaction) {

        return TransactionResponse.builder()
                .id(transaction.getId())
                .senderAccountId(
                        transaction.getSenderAccount().getId()
                )
                .receiverAccountId(
                        transaction.getReceiverAccount().getId()
                )
                .amount(transaction.getAmount())
                .status(transaction.getStatus())
                .type(transaction.getType())
                .createdAt(transaction.getCreatedAt())
                .build();
    }

    private PixTransactionResponse mapToPixResponse(
            Transaction transaction,
            String senderPixKey,
            String receiverPixKey) {

        return PixTransactionResponse.builder()
                .transactionId(transaction.getId())
                .senderPixKey(senderPixKey)
                .receiverPixKey(receiverPixKey)
                .amount(transaction.getAmount())
                .status(transaction.getStatus())
                .authorizationId(
                        transaction.getAuthorizationId()
                )
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}