package net.chaimae.chatbotservice.dtos;

import java.time.Instant;

public record ChatResponse(
        String question,
        String response,
        Instant timestamp
) {
}