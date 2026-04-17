package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.service.LikeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;

@RestController
@RequestMapping("/api/likes")
@RequiredArgsConstructor
public class LikeController {
    private final LikeService likeService;

    @PostMapping("/toggle/{postId}")
    public ResponseEntity<String> toggleLike(@PathVariable Long postId, Principal principal) {
        String result = likeService.toggleLike(postId, principal.getName());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/count/{postId}")
    public ResponseEntity<Long> countLikes(@PathVariable Long postId) {
        return ResponseEntity.ok(likeService.countLikes(postId));
    }
}

