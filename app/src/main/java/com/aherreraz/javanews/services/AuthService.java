package com.aherreraz.javanews.services;

import com.aherreraz.javanews.config.security.JwtGenerator;
import com.aherreraz.javanews.exceptions.DuplicateUsernameException;
import com.aherreraz.javanews.mappers.UserMapper;
import com.aherreraz.javanews.models.dto.AuthRequest;
import com.aherreraz.javanews.models.dto.AuthResponse;
import com.aherreraz.javanews.models.entity.UserEntity;
import com.aherreraz.javanews.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final JwtGenerator jwtGenerator;

    public AuthResponse register(AuthRequest newUser) {
        if (userRepository.existsByUsername(newUser.username())) {
            throw new DuplicateUsernameException("Username is already taken");
        }

        UserEntity user = userMapper.toEntity(newUser, passwordEncoder);
        userRepository.save(user);

        return new AuthResponse(jwtGenerator.generateToken(newUser.username()));
    }

    public AuthResponse login(AuthRequest credentials) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(credentials.username(), credentials.password()));
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return new AuthResponse(jwtGenerator.generateToken(credentials.username()));
    }
}
