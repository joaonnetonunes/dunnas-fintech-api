package com.dunnas.test.account.dto;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.util.UUID;

@Getter
@Setter
public class CreateAccountRequest {

    @NotNull
    private UUID userId;
}