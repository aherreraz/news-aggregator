package com.aherreraz.javanews.services;

import static java.util.Collections.emptyList;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import com.aherreraz.javanews.models.entity.UserEntity;
import com.aherreraz.javanews.repositories.UserRepository;
import java.util.Optional;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

@ExtendWith(MockitoExtension.class)
@DisplayName("Service | User")
class UserServiceTest {
    @Mock
    private UserRepository repository;

    @InjectMocks
    private UserService service;

    @Nested
    @DisplayName("Load User")
    class LoadByUsernameTest {
        @Test
        @DisplayName("Should get user details")
        void success() {
            UserEntity existing = UserEntity.builder()
                    .id(1)
                    .username("username")
                    .password("password")
                    .build();
            when(repository.findByUsername("username")).thenReturn(Optional.of(existing));

            UserDetails actual = service.loadUserByUsername("username");
            UserDetails expected = new User("username", "password", emptyList());

            assertThat(actual)
                    .usingRecursiveComparison()
                    .ignoringCollectionOrder()
                    .isEqualTo(expected);
        }

        @Test
        @DisplayName("Should throw exception if user is not found")
        void notFound() {
            assertThrows(UsernameNotFoundException.class, () -> {
                when(repository.findByUsername("username")).thenReturn(Optional.empty());
                service.loadUserByUsername("username");
            });
        }
    }
}
