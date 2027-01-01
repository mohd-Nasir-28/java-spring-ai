package com.gen.ai.java_spring_ai.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@ConditionalOnProperty(
        prefix = "app.ai",
        name = "provider",
        havingValue = "openai",
        matchIfMissing = true
)
@RequestMapping("/api/openai/")
public class AIProviderController {

    private final ChatClient chatClient;

    public AIProviderController(@Qualifier("openAIChatClient") ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @PostMapping("/summarize")
    public String summarize(@RequestBody String message){
        return chatClient.prompt()
                .user(message)
                .call()
                .content();
    }
}
