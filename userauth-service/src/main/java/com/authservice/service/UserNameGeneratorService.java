package com.authservice.service;


import com.authservice.repository.UserRepository;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;
import reactor.core.publisher.Mono;

@Singleton
public class UserNameGeneratorService {

    private final UserRepository userRepository;

    @Inject
    public UserNameGeneratorService (UserRepository userRepository){
        this.userRepository=userRepository;
    }

    public  String normalize(String fullName){
        return fullName
                .toLowerCase()
                .trim()
                .replaceAll("[^a-z ]","")
                .replaceAll("\\s+",".");
    }

    public  Mono<String> generate(String fullName) {
        String baseUsername = normalize(fullName);
        return generateUnique(baseUsername, 0);
    }

    private  Mono<String> generateUnique(String base, Integer suffix) {
        String candidate = (suffix == 0)
                ? base
                : base + suffix;

        return userRepository.findByUserName(candidate)
                .flatMap(user->generateUnique(base,suffix+1))
                .switchIfEmpty(Mono.just(candidate));
    }

}


