package com.dunnas.test.kafka.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class TransactionEvent {

    private UUID transactionId;

    private UUID senderAccountId;

    private UUID receiverAccountId;

    private BigDecimal amount;

    private String type;

    private String status;

    private LocalDateTime createdAt;
}