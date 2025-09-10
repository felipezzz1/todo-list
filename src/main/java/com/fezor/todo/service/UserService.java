package com.fezor.todo.service;

import com.fezor.todo.domain.User;
import com.fezor.todo.dto.UserCreateDTO;
import com.fezor.todo.dto.UserDTO;
import com.fezor.todo.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Optional<User> findAll(Long id) {
        return userRepository.findById(id);
    }

    @Transactional
    public UserDTO register(UserCreateDTO dto) {
        if (userRepository.findByEmail(dto.email()).isPresent()) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = new User();
        user.setUsername(dto.username());
        user.setEmail(dto.email());
        user.setPassword(passwordEncoder.encode(dto.password()));

        User saved = userRepository.save(user);

        return new UserDTO(saved.getId(), saved.getUsername(), saved.getEmail());
    }
    public void deleteUser(User user) {
        userRepository.delete(user);
    }

}
