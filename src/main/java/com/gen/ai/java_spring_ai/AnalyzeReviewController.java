package com.gen.ai.java_spring_ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.ChatClientResponse;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/vertexai")
public class AnalyzeReviewController {

    private static final String SYSTEM_MESSAGE = """
        You are an expert customer review analyzer.
        Analyze the provided review comments and respond with:
        1. Sentiment: Positive, Negative, or Neutral.
        2. Summary: A clear, one-line summary of the main feedback.
        """;

    private final ChatClient chatClient;

    public AnalyzeReviewController(ChatClient chatClient){
        this.chatClient = chatClient;
    }

    @PostMapping("review-response")
    public ChatClientResponse analyzeReview(String message){
        return chatClient.prompt()
                .system(SYSTEM_MESSAGE)
                .user(message)
                .call()
                .chatClientResponse();
    }
}
