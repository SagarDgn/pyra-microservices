package com.authservice.usecase.auth.login;

import com.authservice.core.usecase.UseCase;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record AuthenticateUserUseCaseResponse(
        String token,
        String message,
        String[] permission,
        String userName
)
implements UseCase.Response {
}
