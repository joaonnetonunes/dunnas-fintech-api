package com.dunnas.test.account.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.DecimalMin;
import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Getter
@Setter
public class DepositRequest {

    @NotNull
    @DecimalMin(value = "0.01")
    private BigDecimal amount;
}