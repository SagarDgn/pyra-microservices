package com.authservice.controller;

import com.authservice.core.response.RestResponse;
import com.authservice.usecase.auth.login.AuthenticateUserUseCase;
import com.authservice.usecase.auth.login.AuthenticateUserUseCaseRequest;
import com.authservice.usecase.auth.login.AuthenticateUserUseCaseResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;
import reactor.core.publisher.Mono;

@Controller("api/v1")
public class AuthenticateUserController {

    private final AuthenticateUserUseCase authenticateUserUseCase;

    @Inject
    public AuthenticateUserController(AuthenticateUserUseCase authenticateUserUseCase){
        this.authenticateUserUseCase=authenticateUserUseCase;
    }

    @Post("/login")
    public Mono<RestResponse<AuthenticateUserUseCaseResponse>> login(@Body AuthenticateUserUseCaseRequest request){
        return authenticateUserUseCase.execute(request)
                .map(RestResponse::success)
                .onErrorResume(err-> Mono.just(RestResponse.error("Error on endpoint"+err.getLocalizedMessage())));
    }
}
