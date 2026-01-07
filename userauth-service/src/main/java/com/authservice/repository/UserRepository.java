package com.authservice.repository;

import com.authservice.entity.UserEntity;
import io.micronaut.data.annotation.Query;
import io.micronaut.data.model.query.builder.sql.Dialect;
import io.micronaut.data.r2dbc.annotation.R2dbcRepository;
import io.micronaut.data.repository.reactive.ReactorCrudRepository;
import reactor.core.publisher.Mono;

@R2dbcRepository(
        dialect = Dialect.POSTGRES
)
public interface UserRepository extends ReactorCrudRepository<UserEntity,Integer> {
    Mono<UserEntity> findByUserName(String userName);

    @Query("UPDATE UserEntity u SET u.isLoggedIn = :status WHERE u.userName = :userName")
    Mono<Void> updateLoginStatus(String userName, boolean status);
}
