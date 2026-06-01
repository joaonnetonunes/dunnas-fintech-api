package com.dunnas.test.user.dto;

import com.dunnas.test.common.enums.UserRole;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Builder
public class UserResponse {

    private UUID id;

    private String name;

    private String email;

    private UserRole role;

    private LocalDateTime createdAt;
}