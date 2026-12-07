package net.chaimae.chatbotservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import net.chaimae.chatbotservice.dtos.ChatRequest;
import net.chaimae.chatbotservice.dtos.ChatResponse;
import net.chaimae.chatbotservice.services.ChatService;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/chat")
@RequiredArgsConstructor
public class ChatController {

    private final ChatService chatService;

    @PostMapping
    public ChatResponse chat(
            @Valid @RequestBody ChatRequest request) {

        return chatService.chat(request.message());
    }

    @GetMapping
    public ChatResponse chatWithGet(
            @RequestParam String message) {

        return chatService.chat(message);
    }
}