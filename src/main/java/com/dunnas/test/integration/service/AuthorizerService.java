package com.dunnas.test.integration.service;

import com.dunnas.test.integration.client.AuthorizerClient;
import com.dunnas.test.integration.dto.AuthorizerRequest;
import com.dunnas.test.integration.dto.AuthorizerResponse;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthorizerService {

    private final AuthorizerClient authorizerClient;

    @Retryable(
            value = {
                    FeignException.InternalServerError.class,
                    FeignException.ServiceUnavailable.class,
                    FeignException.GatewayTimeout.class
            },
            maxAttempts = 3,
            backoff = @Backoff(delay = 500, multiplier = 2)
    )
    public AuthorizerResponse authorize(AuthorizerRequest request) {

        try {

            return authorizerClient.authorize(request);

        } catch (FeignException.Forbidden ex) {

            AuthorizerResponse response = new AuthorizerResponse();
            response.setAuthorized(false);
            response.setReason("RISK_ANALYSIS");

            return response;
        }
    }

    @Recover
    public AuthorizerResponse recover(
            Exception ex,
            AuthorizerRequest request) {

        AuthorizerResponse response = new AuthorizerResponse();
        response.setAuthorized(false);
        response.setMessage(
                "Authorizer unavailable after 3 attempts"
        );

        return response;
    }
}