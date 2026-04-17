package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor



public class CustomUserDetailsService implements UserDetailsService {

    private final UserRepo userRepo;
    @Override

    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        Users users= userRepo.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("user not found"));

        return org.springframework.security.core.userdetails.User.builder().
                username(users.getEmail()).
                password(users.getPassword()).
                roles(users.getRole().name()).build();
    }
}
