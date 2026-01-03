package com.authservice.usecase.user.add;

import com.authservice.convertor.UserConvertor;
import com.authservice.core.usecase.UseCase;
import com.authservice.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import reactor.core.publisher.Mono;

@Singleton
public class AddUserUseCase implements UseCase<AddUserUseCaseRequest,AddUserUseCaseResponse> {

    private final UserRepository userRepository;

    @Inject
    public AddUserUseCase(UserRepository userRepository){
        this.userRepository= userRepository;
    }

    @Override
    public Mono<AddUserUseCaseResponse> execute(AddUserUseCaseRequest request){
        var userEntity= UserConvertor.toEntity(request);
        return userRepository.save(userEntity)
                .map(userData-> new AddUserUseCaseResponse("User added successfully", userEntity.getId()))
                .onErrorResume(err->Mono.error(new Throwable(
                        "Error on adding user"+ err.getLocalizedMessage())));
    }
}
