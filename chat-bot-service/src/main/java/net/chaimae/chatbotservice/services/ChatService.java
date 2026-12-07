package net.chaimae.chatbotservice.services;

import lombok.RequiredArgsConstructor;

import net.chaimae.chatbotservice.dtos.ChatResponse;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
@RequiredArgsConstructor
public class ChatService {

    private final ChatClient chatClient;

    public ChatResponse chat(String message) {

        String response = chatClient
                .prompt()
                .user(message)
                .call()
                .content();

        return new ChatResponse(
                message,
                response,
                Instant.now()
        );
    }
}