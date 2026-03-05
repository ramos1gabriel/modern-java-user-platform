package com.gabriel.nimbuscore.application.usecase;

import com.gabriel.nimbuscore.application.dto.UserRequest;
import com.gabriel.nimbuscore.application.dto.UserResponse;
import com.gabriel.nimbuscore.application.mapper.UserMapper;
import com.gabriel.nimbuscore.domain.model.User;
import com.gabriel.nimbuscore.domain.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class CreateUserUseCase {

    private final UserRepository userRepository;

    public CreateUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse execute(UserRequest userRequest) {
        validateUserRequest(userRequest);

        //isPresent vem da classe Optional e evita NullPointerException
        if (userRepository.findByEmail(userRequest.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email já cadastrado no sistema");
        }

        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        user.setRoles(userRequest.getRoles());
        user.setActive(userRequest.getActive() != null ? userRequest.getActive() : true);
        user.setCreatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);
        return UserMapper.toResponse(savedUser);
    }

    private void validateUserRequest(UserRequest userRequest) {
        if (userRequest.getName() == null || userRequest.getName().isBlank()) {
            throw new IllegalArgumentException("Nome do usuário é obrigatório");
        }
        if (userRequest.getEmail() == null || userRequest.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email é obrigatório");
        }
        if (userRequest.getPassword() == null || userRequest.getPassword().isBlank()) {
            throw new IllegalArgumentException("Senha é obrigatória");
        }
        if (userRequest.getRoles() == null) {
            throw new IllegalArgumentException("Roles é obrigatório");
        }
    }
}
