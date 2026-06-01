package com.dunnas.test.pix.dto;

import com.dunnas.test.common.enums.PixKeyType;
import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

@Getter
@Setter
public class CreatePixKeyRequest {

    @NotNull
    private PixKeyType pixKeyType;

    @NotBlank
    private String pixKey;
}