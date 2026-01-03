package com.authservice.core.usecase;

import reactor.core.publisher.Mono;

@FunctionalInterface
public interface UseCase <I extends UseCase.Request,  O extends UseCase.Response> {

    interface Request{

    }
    interface Response{

    }

    Mono<O> execute(I request);
}
