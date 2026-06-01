package com.dunnas.test.integration.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Builder
public class AuthorizerRequest {

    private UUID transactionId;

    private Long payerId;

    private Long payeeId;

    private BigDecimal amount;
}