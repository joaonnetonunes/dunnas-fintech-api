package com.dunnas.test.account.service;

import com.dunnas.test.account.dto.AccountResponse;
import com.dunnas.test.account.dto.CreateAccountRequest;
import com.dunnas.test.account.dto.DepositRequest;
import com.dunnas.test.account.entity.Account;
import com.dunnas.test.account.repository.AccountRepository;
import com.dunnas.test.user.entity.User;
import com.dunnas.test.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final AccountRepository accountRepository;
    private final UserRepository userRepository;

    public AccountResponse create(CreateAccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Account account = new Account();
        account.setUser(user);

        Account savedAccount = accountRepository.save(account);

        return toResponse(savedAccount);
    }

    public AccountResponse findById(UUID id) {

        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        return toResponse(account);
    }

    private AccountResponse toResponse(Account account) {

        return AccountResponse.builder()
                .id(account.getId())
                .balance(account.getBalance())
                .active(account.getActive())
                .pixKey(account.getPixKey())
                .pixKeyType(account.getPixKeyType())
                .userId(account.getUser().getId())
                .build();
    }

    public List<AccountResponse> findByUserId(UUID userId) {

        return accountRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public AccountResponse deposit(
            UUID accountId,
            DepositRequest request) {

        Account account = accountRepository.findById(accountId)
                .orElseThrow(() ->
                        new RuntimeException("Account not found"));

        account.setBalance(
                account.getBalance().add(request.getAmount())
        );

        account = accountRepository.save(account);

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