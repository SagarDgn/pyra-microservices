package com.authservice.usecase.user.add;

import com.authservice.core.usecase.UseCase;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record AddUserUseCaseResponse(

        String message,
        Integer id,
        String userName
)
implements UseCase.Response {
}
