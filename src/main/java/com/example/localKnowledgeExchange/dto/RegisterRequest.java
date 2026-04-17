package com.example.localKnowledgeExchange.dto;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Builder
public class RegisterRequest {

    private String username;
    private String email;
    private String password;
    private String domain;
    private String city;
    private int experience;
}
