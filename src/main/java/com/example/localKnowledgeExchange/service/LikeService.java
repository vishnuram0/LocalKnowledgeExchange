package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.entity.Post;
import com.example.localKnowledgeExchange.entity.PostLike;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.PostLikeRepository;
import com.example.localKnowledgeExchange.repo.PostRepository;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LikeService {
    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;
    private final UserRepo userRepository;

    public String toggleLike(Long postId, String userEmail) {
        Users user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Post post = postRepository.findById(postId)
                .orElseThrow(() -> new RuntimeException("Post not found"));

        if (postLikeRepository.existsByPostIdAndUserId(postId, user.getId())) {
            postLikeRepository.deleteByPostIdAndUserId(postId, user.getId());
            return "Unliked";
        } else {
            PostLike like = PostLike.builder().post(post).user(user).build();
            postLikeRepository.save(like);
            return "Liked";
        }
    }

    public long countLikes(Long postId) {
        return postLikeRepository.countByPostId(postId);
    }
}

