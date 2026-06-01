package com.dunnas.test.pix.service;

import com.dunnas.test.account.dto.AccountResponse;
import com.dunnas.test.account.entity.Account;
import com.dunnas.test.account.repository.AccountRepository;
import com.dunnas.test.pix.dto.CreatePixKeyRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PixService {

    private final AccountRepository accountRepository;

    public AccountResponse registerPixKey(
            UUID accountId,
            CreatePixKeyRequest request) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        accountRepository.findByPixKey(request.getPixKey())
                .ifPresent(existing -> {
                    throw new RuntimeException("Pix key already exists");
                });

        account.setPixKey(request.getPixKey());
        account.setPixKeyType(request.getPixKeyType());

        Account saved = accountRepository.save(account);

        return AccountResponse.builder()
                .id(saved.getId())
                .balance(saved.getBalance())
                .active(saved.getActive())
                .pixKey(saved.getPixKey())
                .pixKeyType(saved.getPixKeyType())
                .userId(saved.getUser().getId())
                .build();
    }

    public AccountResponse findByPixKey(String pixKey) {

        Account account = accountRepository.findByPixKey(pixKey)
                .orElseThrow(() -> new RuntimeException("Pix key not found"));

        return AccountResponse.builder()
                .id(account.getId())
                .balance(account.getBalance())
                .active(account.getActive())
                .pixKey(account.getPixKey())
                .pixKeyType(account.getPixKeyType())
                .userId(account.getUser().getId())
                .build();
    }
}