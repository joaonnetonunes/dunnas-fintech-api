package com.dunnas.test.integration.client;

import com.dunnas.test.integration.dto.AuthorizerRequest;
import com.dunnas.test.integration.dto.AuthorizerResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "authorizerClient",
        url = "${authorizer.url}"
)
public interface AuthorizerClient {

    @PostMapping("/api/v1/authorize")
    AuthorizerResponse authorize(
            @RequestBody AuthorizerRequest request
    );
}