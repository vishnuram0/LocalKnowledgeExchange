package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.entity.Comment;
import com.example.localKnowledgeExchange.entity.Post;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.CommentRepository;
import com.example.localKnowledgeExchange.repo.PostRepository;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepo userRepository;

    public Comment addComment(Long postId, String content, String userEmail) {
        Users user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        Comment comment = Comment.builder()
                .content(content)
                .createdAt(LocalDateTime.now())
                .post(post)
                .createdBy(user)
                .build();

        return commentRepository.save(comment);
    }

    public List<Comment> getComments(Long postId) {
        return commentRepository.findByPostId(postId);
    }
}

