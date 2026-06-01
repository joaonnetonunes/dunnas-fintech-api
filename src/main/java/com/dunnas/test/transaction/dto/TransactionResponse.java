package com.dunnas.test.transaction.dto;

import com.dunnas.test.common.enums.TransactionStatus;
import com.dunnas.test.common.enums.TransactionType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class TransactionResponse {

    private UUID id;

    private UUID senderAccountId;

    private UUID receiverAccountId;

    private BigDecimal amount;

    private TransactionStatus status;

    private TransactionType type;

    private LocalDateTime createdAt;
}