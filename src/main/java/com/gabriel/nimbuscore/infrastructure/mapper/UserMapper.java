package com.gabriel.nimbuscore.infrastructure.mapper;

import com.gabriel.nimbuscore.domain.model.User;
import com.gabriel.nimbuscore.infrastructure.repository.MongoUserEntity;

public class UserMapper {
    public static MongoUserEntity toEntity(User user) {
        return new MongoUserEntity(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getPassword(),
                user.getRoles(),
                user.getActive(),
                user.getCreatedAt()
        );
    }

    public static User toDomain(MongoUserEntity entity) {
        return new User(
                entity.getId(),
                entity.getName(),
                entity.getEmail(),
                entity.getPassword(),
                entity.getRoles(),
                entity.getActive(),
                entity.getCreatedAt()
        );
    }
}
