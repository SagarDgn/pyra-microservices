package com.authservice.usecase.user.add;

import com.authservice.convertor.UserConvertor;
import com.authservice.core.usecase.UseCase;
import com.authservice.repository.UserRepository;
import com.authservice.service.UserNameGeneratorService;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import reactor.core.publisher.Mono;

@Singleton
public class AddUserUseCase implements UseCase<AddUserUseCaseRequest,AddUserUseCaseResponse> {

    private final UserRepository userRepository;

    private final UserNameGeneratorService userNameGeneratorService;

    @Inject
    public AddUserUseCase(UserRepository userRepository,
                          UserNameGeneratorService userNameGeneratorService){
        this.userRepository= userRepository;
        this.userNameGeneratorService=userNameGeneratorService;
    }

    @Override
    public Mono<AddUserUseCaseResponse> execute(AddUserUseCaseRequest request){
        return userNameGeneratorService.generate(request.fullName())
                .map(username->UserConvertor.toEntity(request,username))
                .flatMap(userRepository::save)
                .map(userData-> new AddUserUseCaseResponse("User added successfully", userData.getId(), userData.getUserName()))
                .onErrorResume(err->Mono.error(new Throwable("Error on adding user"+ err.getLocalizedMessage())));
    }
}
