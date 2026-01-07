package com.authservice.usecase.user.get;

import com.authservice.convertor.UserConvertor;
import com.authservice.core.usecase.UseCase;
import com.authservice.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import reactor.core.publisher.Mono;

@Singleton
public class GetSingleUserUseCase implements UseCase<GetUserUseCaseRequest,GetUserUseCaseResponse> {

    private final UserRepository userRepository;

    @Inject
    public GetSingleUserUseCase(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    @Override
    public Mono<GetUserUseCaseResponse> execute(GetUserUseCaseRequest request) {
        return userRepository.findById(request.userId())
                .map(UserConvertor::toGetUserData)
                .onErrorResume(err-> Mono.error(new Throwable("Error on usecase while fetching user"+err.getLocalizedMessage())));
    }
}
