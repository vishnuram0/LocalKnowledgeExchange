package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.entity.Comment;
import com.example.localKnowledgeExchange.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping("/add/{postId}")
    public ResponseEntity<Comment> addComment(
            @PathVariable Long postId,
            @RequestParam String content,
            Principal principal) {
        Comment comment = commentService.addComment(postId, content, principal.getName());
        return ResponseEntity.ok(comment);
    }

    @GetMapping("/post/{postId}")
    public ResponseEntity<List<Comment>> getComments(@PathVariable Long postId) {
        return ResponseEntity.ok(commentService.getComments(postId));
    }
}

