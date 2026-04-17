package com.example.localKnowledgeExchange.service;

import com.example.localKnowledgeExchange.entity.Notification;
import com.example.localKnowledgeExchange.entity.Users;
import com.example.localKnowledgeExchange.repo.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class NotificationService {
    private final NotificationRepository notificationRepository;

    public void sendNotification(Users recipient,String message){
        Notification notification=Notification.builder()
                .recipient(recipient)
                .message(message)
                .createdAt(LocalDateTime.now())
                .isRead(false)
                .build();
        notificationRepository.save(notification);
    }
    public List<Notification> getUserNotification(Users user){
        return notificationRepository.findByRecipientOrderByCreatedAtDesc(user);
    }
    public void markAsRead(Long notificationId){
        Notification notification=notificationRepository.findById(notificationId)
                .orElseThrow(()->new RuntimeException("notification not found"));
        notification.setRead(true);
        notificationRepository.save(notification);
    }
}
