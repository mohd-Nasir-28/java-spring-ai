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
        havingValue = "ollama",
        matchIfMissing = true
)
@RequestMapping("/api/ollama/chat")
public class OllamaChatClientController {

    private static final String SYSTEM_MESSAGE = "Ensure Email should be polite, clear" +
    "use proper formal  and respectful mail.";

    private  final ChatClient chatClient;

    public OllamaChatClientController(@Qualifier ("ollamaChatClient") ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @PostMapping("/draftEmail")
    public String draftEmail(@RequestBody String message){
        return chatClient.prompt().system(SYSTEM_MESSAGE).user(message).call().content();
    }
}
