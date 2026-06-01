package com.dunnas.test.transaction.controller;

import com.dunnas.test.transaction.dto.CreatePixTransactionRequest;
import com.dunnas.test.transaction.dto.CreateTransactionRequest;
import com.dunnas.test.transaction.dto.PixTransactionResponse;
import com.dunnas.test.transaction.dto.TransactionResponse;
import com.dunnas.test.transaction.service.TransactionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;

@RestController
@RequestMapping("/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/internal-transfer")
    @ResponseStatus(HttpStatus.CREATED)
    public TransactionResponse createInternalTransfer(
            @Valid @RequestBody CreateTransactionRequest request) {

        return transactionService.transfer(request);
    }

    @PostMapping("/pix")
    @ResponseStatus(HttpStatus.CREATED)
    public PixTransactionResponse createPixTransaction(
            @Valid @RequestBody CreatePixTransactionRequest request) {

        return transactionService.transferByPix(request);
    }
}