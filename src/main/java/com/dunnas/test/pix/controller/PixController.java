package com.dunnas.test.pix.controller;

import com.dunnas.test.account.dto.AccountResponse;
import com.dunnas.test.pix.dto.CreatePixKeyRequest;
import com.dunnas.test.pix.service.PixService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.UUID;

@RestController
@RequestMapping("/pix")
@RequiredArgsConstructor
public class PixController {

    private final PixService pixService;

    @PostMapping("/accounts/{accountId}/keys")
    public ResponseEntity<AccountResponse> registerPixKey(
            @PathVariable UUID accountId,
            @Valid @RequestBody CreatePixKeyRequest request) {

        return ResponseEntity.ok(
                pixService.registerPixKey(accountId, request)
        );
    }

    @GetMapping("/keys/{pixKey}")
    public ResponseEntity<AccountResponse> findByPixKey(
            @PathVariable String pixKey) {

        return ResponseEntity.ok(
                pixService.findByPixKey(pixKey)
        );
    }
}