package com.dunnas.test.transaction.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Getter
@Setter
public class CreatePixTransactionRequest {

    @NotBlank
    private String senderPixKey;

    @NotBlank
    private String receiverPixKey;

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;
}