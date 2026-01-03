package com.authservice.usecase.user.get;

import com.authservice.core.usecase.UseCase;
import io.micronaut.serde.annotation.Serdeable;

@Serdeable
public record GetUserUseCaseRequest(

)
implements UseCase.Request {
}
