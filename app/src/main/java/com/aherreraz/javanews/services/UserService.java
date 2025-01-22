package com.aherreraz.javanews.services;

import static java.util.Collections.emptyList;

import com.aherreraz.javanews.models.entity.UserEntity;
import com.aherreraz.javanews.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {
    private final UserRepository repository;

    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserEntity user = repository
                .findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException(String.format("Username %s not found", username)));

        return new User(user.getUsername(), user.getPassword(), emptyList());
    }
}
