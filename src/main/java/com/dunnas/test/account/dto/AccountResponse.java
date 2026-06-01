package com.dunnas.test.account.dto;

import com.dunnas.test.common.enums.PixKeyType;
import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.util.UUID;

@Getter
@Builder
public class AccountResponse {

    private UUID id;

    private BigDecimal balance;

    private Boolean active;

    private String pixKey;

    private PixKeyType pixKeyType;

    private UUID userId;
}