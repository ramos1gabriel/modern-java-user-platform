package com.gabriel.nimbuscore.infrastructure.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface SpringDataUserMongoRepository
        extends MongoRepository<MongoUserEntity, String> {

    Optional<MongoUserEntity> findByEmail(String email);
}
