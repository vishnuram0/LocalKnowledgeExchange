package com.example.localKnowledgeExchange.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter  @NoArgsConstructor @AllArgsConstructor
public class CommunityRequest {
    private String name;
    private String domain;
    private String city;
}
