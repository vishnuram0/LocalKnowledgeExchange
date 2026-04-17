package com.example.localKnowledgeExchange.repo;

import com.example.localKnowledgeExchange.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PostLikeRepository extends JpaRepository<PostLike,Long> {
    boolean existsByPostIdAndUserId(Long postId,Long UserId);
    void deleteByPostIdAndUserId(Long postId,Long userId);
    long countByPostId(Long postId);
}
