package com.ssafy.trip.ai.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BasicAiChatService implements AiChatService {

    private final ChatClient chatClient;

    @Override
    public String chat(String message) {
        return chatClient.prompt()
                         .user(message)
                         .call()
                         .content();
    }
}
