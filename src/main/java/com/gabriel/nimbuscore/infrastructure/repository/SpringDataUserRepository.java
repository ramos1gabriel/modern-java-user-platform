package com.gabriel.nimbuscore.infrastructure.repository;

import com.gabriel.nimbuscore.domain.model.User;
import com.gabriel.nimbuscore.domain.repository.UserRepository;
import com.gabriel.nimbuscore.infrastructure.mapper.UserMapper;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class SpringDataUserRepository implements UserRepository {
    private final SpringDataUserMongoRepository mongoRepository;

    public SpringDataUserRepository(SpringDataUserMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public User save(User user) {
        MongoUserEntity entity = UserMapper.toEntity(user);
        MongoUserEntity saved = mongoRepository.save(entity);
        return UserMapper.toDomain(saved);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        return mongoRepository.findByEmail(email).map(UserMapper::toDomain);
    }

    @Override
    public Optional<User> findById(String id) {
        return mongoRepository.findById(id).map(UserMapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return List.of();
    }
}
