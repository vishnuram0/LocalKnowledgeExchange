package com.example.localKnowledgeExchange.repo;

import com.example.localKnowledgeExchange.entity.Notification;
import com.example.localKnowledgeExchange.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationRepository extends JpaRepository<Notification,Long> {
    List<Notification> findByRecipientOrderByCreatedAtDesc(Users recipient);
}
