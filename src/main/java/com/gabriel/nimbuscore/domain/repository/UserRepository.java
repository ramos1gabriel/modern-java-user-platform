package com.gabriel.nimbuscore.domain.repository;

import com.gabriel.nimbuscore.domain.model.User;

import java.util.List;
import java.util.Optional;
public interface UserRepository {
        User save(User user);
        Optional<User> findByEmail(String email);
        Optional<User> findById(String id);
        List<User> findAll();
}

