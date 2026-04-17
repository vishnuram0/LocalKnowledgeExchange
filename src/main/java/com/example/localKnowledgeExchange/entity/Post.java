package com.example.localKnowledgeExchange.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Getter @Table(name = "posts")
@Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Post {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String content;
    private String fileUrl;

    private LocalDateTime createdAt;

    @ManyToOne @JoinColumn(name = "author_id")
    private Users author;

    @ManyToOne @JoinColumn(name = "commmunity_id")
    private Community community;
    @ManyToOne @JoinColumn(name = "created_by")
    private Users createdBy;
}
