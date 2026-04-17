package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.entity.Notification;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.NotificationRepository;
import com.example.localKnowledgeExchange.repo.UserRepo;
import com.example.localKnowledgeExchange.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {
    private final NotificationService notificationService;
    private final UserRepo userRepo;


    @GetMapping
    public ResponseEntity<List<Notification>> getNotification(Authentication authentication){
        String email=authentication.getName();
        Users user=userRepo.findByEmail(email)
                .orElseThrow(()->new RuntimeException("user not found"));

        List<Notification> notifications=notificationService.getUserNotification(user);
        return ResponseEntity.ok(notifications);
    }
    @PutMapping("/{id}/read")
    public ResponseEntity<String> markAsRead(@PathVariable Long id) {
        notificationService.markAsRead(id);
        return ResponseEntity.ok("Notification marked as read");
    }
}
