package com.authservice.usecase.auth.login;

import com.authservice.core.security.JwtUtils;
import com.authservice.core.security.SecurityUtils;
import com.authservice.core.usecase.UseCase;
import com.authservice.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import reactor.core.publisher.Mono;


@Singleton
public class AuthenticateUserUseCase implements UseCase<AuthenticateUserUseCaseRequest,AuthenticateUserUseCaseResponse> {

    private final UserRepository userRepository;

    @Inject
    public AuthenticateUserUseCase(UserRepository userRepository){
        this.userRepository= userRepository;
    }

    @Override
    public Mono<AuthenticateUserUseCaseResponse> execute(AuthenticateUserUseCaseRequest request) {
        return userRepository.findByUserName(request.userName())
                .switchIfEmpty(Mono.error(new Throwable("User not found")))
                .filter(userEntity-> SecurityUtils.verifyPassword(request.password(),userEntity.getPassword()))
                .switchIfEmpty(Mono.error(new Throwable("Invalid password")))
                .flatMap(userEntity->
                        Mono.just(new AuthenticateUserUseCaseResponse(
                       JwtUtils.generateToken
                               (userEntity.getUserName(), String.valueOf(userEntity.getUserRole())),
                        "Success Authenticate",
                       new String[]{String.valueOf(userEntity.getUserRole())},
                        userEntity.getUserName()
                )))
                .onErrorResume(err->Mono.error(new Throwable("User Login failed"+ err.getLocalizedMessage())));
    }
}
