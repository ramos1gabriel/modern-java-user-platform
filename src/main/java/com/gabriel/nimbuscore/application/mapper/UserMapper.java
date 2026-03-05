package com.gabriel.nimbuscore.application.mapper;

import com.gabriel.nimbuscore.application.dto.UserRequest;
import com.gabriel.nimbuscore.application.dto.UserResponse;
import com.gabriel.nimbuscore.domain.model.User;
import com.gabriel.nimbuscore.domain.model.enums.RolesEnum;

import java.time.LocalDateTime;
import java.util.List;

public class UserMapper {
    public static User toDomain(UserRequest request) {
        return new User(
                null,
                request.getName(),
                request.getEmail(),
                request.getPassword(),
                List.of(RolesEnum.USER),
                true,
                LocalDateTime.now()
        );
    }

    public static UserResponse toResponse(User user) {
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRoles()
        );
    }

}
