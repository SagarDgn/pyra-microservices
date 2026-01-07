package com.authservice.usecase.auth.login;

import com.authservice.core.usecase.UseCase;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;

@Serdeable
public record AuthenticateUserUseCaseRequest(
        @NotBlank(message = "Username required for login")
        String userName,

        @NotBlank(message = "Password required for login")
        String password
)implements UseCase.Request {
}
