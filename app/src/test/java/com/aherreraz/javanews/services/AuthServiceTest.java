package com.aherreraz.javanews.services;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import com.aherreraz.javanews.config.security.JwtGenerator;
import com.aherreraz.javanews.exceptions.DuplicateUsernameException;
import com.aherreraz.javanews.mappers.UserMapper;
import com.aherreraz.javanews.mappers.UserMapperImpl;
import com.aherreraz.javanews.models.dto.AuthRequest;
import com.aherreraz.javanews.models.dto.AuthResponse;
import com.aherreraz.javanews.models.entity.UserEntity;
import com.aherreraz.javanews.repositories.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

@ExtendWith(MockitoExtension.class)
@DisplayName("Service | Auth")
class AuthServiceTest {
    @Spy
    private final UserMapper userMapper = new UserMapperImpl();

    @Mock
    private UserRepository repository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtGenerator jwtGenerator;

    @InjectMocks
    private AuthService service;

    @Nested
    @DisplayName("Register User")
    class RegisterUserTest {
        @Test
        @DisplayName("Should register user")
        void success() {
            when(repository.existsByUsername("username")).thenReturn(false);
            when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
            when(jwtGenerator.generateToken("username")).thenReturn("token");

            AuthRequest newUser = new AuthRequest("username", "password");
            AuthResponse actualResponse = service.register(newUser);
            AuthResponse expectedResponse = new AuthResponse("token");

            assertThat(actualResponse).usingRecursiveComparison().isEqualTo(expectedResponse);

            ArgumentCaptor<UserEntity> captor = ArgumentCaptor.forClass(UserEntity.class);
            verify(repository).save(captor.capture());

            UserEntity actualEntity = captor.getValue();
            UserEntity expectedEntity = UserEntity.builder()
                    .username("username")
                    .password("encodedPassword")
                    .build();
            assertThat(actualEntity).usingRecursiveComparison().isEqualTo(expectedEntity);
        }

        @Test
        @DisplayName("Should throw exception when username is already taken")
        void duplicate() {
            assertThrows(DuplicateUsernameException.class, () -> {
                when(repository.existsByUsername("username")).thenReturn(true);
                AuthRequest newUser = new AuthRequest("username", "password");
                service.register(newUser);
            });
        }
    }
}
