package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.entity.Community;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.CommentRepository;
import com.example.localKnowledgeExchange.repo.CommunityRepo;
import com.example.localKnowledgeExchange.repo.PostRepository;
import com.example.localKnowledgeExchange.repo.UserRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController

@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final PostRepository postRepository;
    private final CommentRepository commentRepository;
    private final CommunityRepo communityRepository;
    private final UserRepo userRepository;

    // Delete a post
    @DeleteMapping("/post/{postId}")
    public ResponseEntity<String> deletePost(@PathVariable Long postId) {
        postRepository.deleteById(postId);
        return ResponseEntity.ok("Post deleted successfully");
    }

    // Delete a comment
    @DeleteMapping("/comment/{commentId}")
    public ResponseEntity<String> deleteComment(@PathVariable Long commentId) {
        commentRepository.deleteById(commentId);
        return ResponseEntity.ok("Comment deleted successfully");
    }

    // Remove a user from a community
    @PostMapping("/community/{communityId}/removeUser/{userId}")
    public ResponseEntity<String> removeUserFromCommunity(
            @PathVariable Long communityId,
            @PathVariable Long userId) {

        Community community = communityRepository.findById(communityId)
                .orElseThrow(() -> new RuntimeException("Community not found"));
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (community.getMembers() != null) {
            community.getMembers().remove(user);
            communityRepository.save(community);
        }

        return ResponseEntity.ok("User removed from community");
    }

    // Optional: ban user completely
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Long userId) {
        userRepository.deleteById(userId);
        return ResponseEntity.ok("User deleted successfully");
    }
}

