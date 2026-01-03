package com.authservice.controller;

import com.authservice.core.response.RestResponse;
import com.authservice.usecase.user.add.AddUserUseCase;
import com.authservice.usecase.user.add.AddUserUseCaseRequest;
import com.authservice.usecase.user.add.AddUserUseCaseResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;
import reactor.core.publisher.Mono;

@Controller("/api/v1")
public class UserController {

    private final AddUserUseCase addUserUseCase;

    @Inject
    public UserController(AddUserUseCase addUserUseCase){
        this.addUserUseCase=addUserUseCase;
    }

    @Post("/user/add")
    public Mono<RestResponse<AddUserUseCaseResponse>> post(@Body AddUserUseCaseRequest request){
       return addUserUseCase.execute(request)
               .map(RestResponse::success)
               .onErrorResume(err->Mono.just(RestResponse.error("Error happened on endpoint"+err.getLocalizedMessage())));

    }
}
