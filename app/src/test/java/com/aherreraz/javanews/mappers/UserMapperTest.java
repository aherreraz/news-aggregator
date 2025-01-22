package com.aherreraz.javanews.mappers;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

import com.aherreraz.javanews.models.dto.AuthRequest;
import com.aherreraz.javanews.models.entity.UserEntity;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.security.crypto.password.PasswordEncoder;

@DisplayName("Mapper | User")
class UserMapperTest {
    private final UserMapper userMapper = new UserMapperImpl();

    @Test
    @DisplayName("Should convert AuthRequest to UserEntity")
    void shouldConvertAuthRequestToUserEntity() {
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        when(passwordEncoder.encode("password")).thenReturn("encodedPassword");
        AuthRequest authRequest = new AuthRequest("username", "password");

        UserEntity actual = userMapper.toEntity(authRequest, passwordEncoder);
        UserEntity expected = UserEntity.builder()
                .username("username")
                .password("encodedPassword")
                .build();

        assertThat(actual).usingRecursiveComparison().ignoringCollectionOrder().isEqualTo(expected);
    }
}
