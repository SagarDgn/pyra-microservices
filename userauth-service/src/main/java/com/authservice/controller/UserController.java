package com.authservice.controller;

import com.authservice.core.response.RestResponse;
import com.authservice.usecase.user.add.AddUserUseCase;
import com.authservice.usecase.user.add.AddUserUseCaseRequest;
import com.authservice.usecase.user.add.AddUserUseCaseResponse;
import com.authservice.usecase.user.get.GetSingleUserUseCase;
import com.authservice.usecase.user.get.GetUserUseCase;
import com.authservice.usecase.user.get.GetUserUseCaseRequest;
import com.authservice.usecase.user.get.GetUserUseCaseResponse;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Get;
import io.micronaut.http.annotation.Post;
import jakarta.inject.Inject;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Controller("/api/v1")
public class UserController {

    private final AddUserUseCase addUserUseCase;
    private final GetUserUseCase getUserUseCase;
    private final GetSingleUserUseCase getSingleUserUseCase;

    @Inject
    public UserController(AddUserUseCase addUserUseCase,
                          GetUserUseCase getUserUseCase,
                          GetSingleUserUseCase getSingleUserUseCase){
        this.addUserUseCase=addUserUseCase;
        this.getUserUseCase= getUserUseCase;
        this.getSingleUserUseCase= getSingleUserUseCase;
    }

    @Post("/user/add")
    public Mono<RestResponse<AddUserUseCaseResponse>> post(@Body AddUserUseCaseRequest request){
       return addUserUseCase.execute(request)
               .map(RestResponse::success)
               .onErrorResume(err->Mono.just(RestResponse.error("Error happened on endpoint"+err.getLocalizedMessage())));

    }

    @Get("/users")
    public Flux<RestResponse<GetUserUseCaseResponse>> get(){
        return getUserUseCase.execute()
                .map(RestResponse::success)
                .onErrorResume(err->
                       Flux.just(RestResponse.error("Error on fetching user"+ err.getLocalizedMessage())));
    }

    @Post("/user")
    public Mono<RestResponse<GetUserUseCaseResponse>> getSingleUser(@Body GetUserUseCaseRequest request){
        return getSingleUserUseCase.execute(request)
                .map(RestResponse::success)
                .onErrorResume(err->Mono.just(RestResponse.error("Error on endpoint in single user"+ err.getLocalizedMessage())));

    }
}
