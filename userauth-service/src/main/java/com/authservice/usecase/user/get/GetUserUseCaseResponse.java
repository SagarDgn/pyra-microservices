package com.authservice.usecase.user.get;

import com.authservice.core.usecase.UseCase;
import com.authservice.domain.USER_ROLE;
import com.authservice.domain.USER_STATUS;
import io.micronaut.serde.annotation.Serdeable;

import java.time.Instant;

@Serdeable
public record GetUserUseCaseResponse(
        Integer userId,
        String fullName,
        String userName,
        String password,
        USER_ROLE role,
        USER_STATUS status,
        Instant createdAt
)
implements UseCase.Response {
}
