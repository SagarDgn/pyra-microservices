package com.authservice.entity;

import com.authservice.domain.USER_ROLE;
import com.authservice.domain.USER_STATUS;
import io.micronaut.core.annotation.Introspected;
import io.micronaut.data.annotation.*;
import io.micronaut.data.model.DataType;
import io.micronaut.serde.annotation.Serdeable;
import lombok.Getter;
import lombok.Setter;

import javax.print.DocFlavor;
import java.time.Instant;


@MappedEntity("users_data")
@Serdeable
@Introspected
@Getter
@Setter
public class UserEntity {

    @Id
    @GeneratedValue
    @MappedProperty("user_id")
    private Integer id;

    @MappedProperty("user_full_name")
    private String fullName;

    @MappedProperty("user_name")
    @Index(columns = {}, unique = true)
    private String userName;

    @MappedProperty("user_email")
    private String email;

    @MappedProperty("user_password")
    private String password;

    @MappedProperty(value = "user_role", type = DataType.STRING)
    private USER_ROLE userRole;

    @MappedProperty(value = "user_status", type = DataType.STRING)
    private USER_STATUS userStatus;

    private Boolean isLoggedIn;

    @MappedProperty("created_date")
    @DateCreated
    private Instant createdAt;

    @MappedProperty("updated_date")
    @DateUpdated
    private Instant updatedDate;

}
