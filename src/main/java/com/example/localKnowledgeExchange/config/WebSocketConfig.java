package com.example.localKnowledgeExchange.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Client will connect here → ws://localhost:8080/ws
        registry.addEndpoint("/chat")
                .setAllowedOriginPatterns("*")  // allow frontend (React/Angular/etc.)
                .withSockJS(); // fallback if WebSocket not available
    }

    @Override
    public void configureMessageBroker(MessageBrokerRegistry registry) {
        // Prefix for messages from server → client
        registry.enableSimpleBroker("/topic");

        // Prefix for messages client → server
        registry.setApplicationDestinationPrefixes("/app");
    }
}

