package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.dto.AuthResponse;
import com.example.localKnowledgeExchange.dto.LoginRequest;
import com.example.localKnowledgeExchange.dto.RegisterRequest;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.model.Roles;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse register(RegisterRequest request){
        if(userRepo.existsByEmail(request.getEmail())){
            throw new RuntimeException("email already exists");
        }
        Users users = Users.builder().username(request.getUsername()).
                email(request.getEmail()).
                password(passwordEncoder.encode(request.getPassword())).
                domain(request.getDomain()).city(request.getCity()).
                experience(request.getExperience()).role(Roles.USER).build();

        userRepo.save(users);
        String token=jwtService.generateToken(users.getEmail());
                return new AuthResponse(token);
    }
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        Users users = userRepo.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(users.getEmail());
        return new AuthResponse(token);
    }
}
