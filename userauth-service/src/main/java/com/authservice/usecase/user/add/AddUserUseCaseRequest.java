package com.authservice.usecase.user.add;

import com.authservice.core.usecase.UseCase;
import io.micronaut.serde.annotation.Serdeable;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Serdeable
public record AddUserUseCaseRequest(
        @NotBlank(message = "Full name is required")
        String fullName,

        @Size(min = 3)
        @NotBlank(message = "Username is required")
        String userName,

        @NotBlank(message = "Email is required")
        @Email(message = "Should be proper email format")
        String email,

        @NotBlank(message = "Password is required")
        @Size(min = 8)
        String password
)
implements UseCase.Request {
}
