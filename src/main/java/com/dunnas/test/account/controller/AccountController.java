package com.dunnas.test.account.controller;

import com.dunnas.test.account.dto.AccountResponse;
import com.dunnas.test.account.dto.CreateAccountRequest;
import com.dunnas.test.account.dto.DepositRequest;
import com.dunnas.test.account.service.AccountService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;
import java.util.UUID;

@SecurityRequirement(name = "bearerAuth")
@RestController
@RequestMapping("/accounts")
@RequiredArgsConstructor
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public ResponseEntity<AccountResponse> create(
            @Valid @RequestBody CreateAccountRequest request) {

        return ResponseEntity.ok(
                accountService.create(request)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<AccountResponse> findById(
            @PathVariable UUID id) {

        return ResponseEntity.ok(
                accountService.findById(id)
        );
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<AccountResponse>> findByUserId(
            @PathVariable UUID userId) {

        return ResponseEntity.ok(
                accountService.findByUserId(userId)
        );
    }

    @PostMapping("/{accountId}/deposit")
    @ResponseStatus(HttpStatus.OK)
    public AccountResponse deposit(
            @PathVariable UUID accountId,
            @Valid @RequestBody DepositRequest request) {

        return accountService.deposit(accountId, request);
    }
}