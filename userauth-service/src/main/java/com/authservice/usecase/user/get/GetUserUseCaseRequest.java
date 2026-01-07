package com.authservice.usecase.user.get;

import com.authservice.core.usecase.UseCase;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.NotBlank;

@Serdeable
public record GetUserUseCaseRequest(
        @NotBlank(message = "Required to get user")
        Integer userId
)
implements UseCase.Request {
}
