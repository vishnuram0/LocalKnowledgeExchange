package com.example.localKnowledgeExchange.dto;

import lombok.*;
import org.springframework.data.convert.Jsr310Converters;

import java.time.LocalDateTime;

@Getter @Setter @Builder @AllArgsConstructor @NoArgsConstructor
public class PostResponse {
    private Long id;
    private  String content;
    private String fileUrl;
    private String authorName;
    private String communityName;
    private LocalDateTime createdAt;
}
