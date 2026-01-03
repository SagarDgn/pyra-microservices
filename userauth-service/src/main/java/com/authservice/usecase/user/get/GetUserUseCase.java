package com.authservice.usecase.user.get;

import com.authservice.convertor.UserConvertor;
import com.authservice.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import reactor.core.publisher.Flux;


import java.util.List;

@Singleton
public class GetUserUseCase {
    private final UserRepository userRepository;

    @Inject
    public GetUserUseCase(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public Flux<GetUserUseCaseResponse> execute(){
        return userRepository.findAll()
                .map(UserConvertor::toGetAllUSer)
                .onErrorResume(err-> Flux.error(new Throwable(
                        "Error on fetching user" +err.getLocalizedMessage())));
    }

}
