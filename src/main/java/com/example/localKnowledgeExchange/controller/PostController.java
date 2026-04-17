package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.dto.PostRequest;
import com.example.localKnowledgeExchange.dto.PostResponse;
import com.example.localKnowledgeExchange.entity.Post;
import com.example.localKnowledgeExchange.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.Principal;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping(value = "/{communityId}",consumes = {"multipart/form-data"})
    public ResponseEntity<PostResponse> createPost(
            @PathVariable Long communityId,
            @RequestPart("content") String content,
            @RequestPart(value = "file",required = false)MultipartFile file,

            Authentication authentication) {

        String userEmail = authentication.getName();
        return ResponseEntity.ok(postService.createPost(communityId, userEmail,content,file));
    }

    @GetMapping("/{communityId}")
    public ResponseEntity<Page<PostResponse>> getPosts(
            @PathVariable Long communityId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(postService.getPosts(communityId, page, size));
    }

    

}

