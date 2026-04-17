package com.example.localKnowledgeExchange.controller;

import com.example.localKnowledgeExchange.dto.ChatMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
@RequiredArgsConstructor
public class ChatController {

    private final SimpMessagingTemplate messagingTemplate;

    @MessageMapping("/community/send")  // messages sent to /app/community/send
    public void sendMessage(ChatMessage message) {
        // Broadcast to a topic specific to the community
        messagingTemplate.convertAndSend(
                "/topic/community." + message.getCommunityId(),
                message
        );
    }
}

