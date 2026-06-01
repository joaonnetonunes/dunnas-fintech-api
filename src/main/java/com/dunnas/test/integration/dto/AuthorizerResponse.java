package com.dunnas.test.integration.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AuthorizerResponse {

    private Boolean authorized;

    private String authorizationId;

    private String reason;

    private String message;

    public boolean isAuthorized() {
        return Boolean.TRUE.equals(authorized);
    }
}