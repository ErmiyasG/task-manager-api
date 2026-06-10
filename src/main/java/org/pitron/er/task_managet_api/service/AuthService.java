package org.pitron.er.task_managet_api.service;

import lombok.RequiredArgsConstructor;

import org.pitron.er.task_managet_api.dto.LoginRequest;
import org.pitron.er.task_managet_api.dto.RegisterRequest;
import org.pitron.er.task_managet_api.model.User;
import org.pitron.er.task_managet_api.repository.UserRepository;
import org.pitron.er.task_managet_api.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repository;

    private final PasswordEncoder passwordEncoder;

    private final JwtService jwtService;

    /**
     * Register
     */
    public String register(RegisterRequest request) {

        if (repository.findByEmail(request.getEmail())
                .isPresent()) {

            throw new RuntimeException(
                    "Email already exists");
        }

        User user = User.builder()
                .id(UUID.randomUUID())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()
                        )
                )
                .build();

        repository.save(user);

        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .authorities("USER")
                        .build();

        return jwtService.generateToken(userDetails);

    }

    /**
     * Login
     */
    public String login(LoginRequest request) {

        User user = repository.findByEmail(
                        request.getEmail())
                .orElseThrow(() ->
                        new BadCredentialsException(
                                "Invalid credentials"));

        if (!passwordEncoder.matches(
                request.getPassword(),
                user.getPassword())) {

            throw new BadCredentialsException(
                    "Invalid credentials");
        }

        UserDetails userDetails =
                org.springframework.security.core.userdetails.User
                        .builder()
                        .username(user.getEmail())
                        .password(user.getPassword())
                        .authorities("USER")
                        .build();

        return jwtService.generateToken(userDetails);

    }

}