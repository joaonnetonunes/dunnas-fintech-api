package com.dunnas.test.transaction.dto;

import com.dunnas.test.common.enums.TransactionStatus;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class PixTransactionResponse {

    private UUID transactionId;

    private String senderPixKey;

    private String receiverPixKey;

    private BigDecimal amount;

    private TransactionStatus status;

    private String authorizationId;

    private LocalDateTime createdAt;
}