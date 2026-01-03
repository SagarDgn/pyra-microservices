package com.authservice.convertor;

import com.authservice.core.security.SecurityUtils;
import com.authservice.domain.USER_ROLE;
import com.authservice.domain.USER_STATUS;
import com.authservice.entity.UserEntity;
import com.authservice.usecase.user.add.AddUserUseCaseRequest;
import com.authservice.usecase.user.get.GetUserUseCaseResponse;

public class UserConvertor {

    private UserConvertor(){}

    public static UserEntity toEntity(AddUserUseCaseRequest request){
        UserEntity userEntity= new UserEntity();
        userEntity.setFullName(request.fullName());
        userEntity.setUserName(request.userName());
        userEntity.setEmail(request.email());
        userEntity.setPassword(SecurityUtils.hashPassword(request.password()));
        userEntity.setUserRole(USER_ROLE.CUSTOMER);
        userEntity.setUserStatus(USER_STATUS.PENDING);
        return userEntity;
    }

    public static GetUserUseCaseResponse toGetAllUSer(UserEntity user){
        return new GetUserUseCaseResponse(
                user.getId(),
                user.getFullName(),
                user.getUserName(),
                user.getEmail(),
                user.getUserRole(),
                user.getUserStatus(),
                user.getCreatedAt()
        );
    }
}
