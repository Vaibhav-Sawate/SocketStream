package com.example.demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer{
    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // 1. Enable a simple "memory-based" message broker
//         // Messages sent to destinations starting with "/topic" will be routed to the broker
        config.enableSimpleBroker("/topic");

        // 2. Define the prefix for messages that are bound for @MessageMapping methods in our Controller
        config.setApplicationDestinationPrefixes("/app");
    }   
    
    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry){
        // 3. Register the "Doorway" where clients will connect
//         // We use SockJS as a fallback for browsers that don't support raw WebSockets
        registry.addEndpoint("/chat-socket")
            .setAllowedOriginPatterns("*")
            .withSockJS();
    }
}