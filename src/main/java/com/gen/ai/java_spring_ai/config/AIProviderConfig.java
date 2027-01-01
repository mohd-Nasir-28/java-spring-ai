package com.gen.ai.java_spring_ai.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIProviderConfig {

    @Bean("openAIChatClient")
    @ConditionalOnProperty(
            prefix = "app.ai",
            name = "provider",
            havingValue = "openai"
    )
    ChatClient openAIChatClient(OpenAiChatModel openAiChatModel) {
        return ChatClient.builder(openAiChatModel).build();
    }
    @Bean("vertexAIChatClient")
    @ConditionalOnProperty(
            prefix = "app.ai",
            name = "provider",
            havingValue = "vertexai"
    )
    ChatClient vertexAIChatClient(VertexAiGeminiChatModel vertexAiGeminiChatModel) {
        return ChatClient.builder(vertexAiGeminiChatModel).build();
    }

    @Bean("ollamaChatClient")
    @ConditionalOnProperty(
            prefix = "app.ai",
            name = "provider",
            havingValue = "ollama",
            matchIfMissing = true
    )
    ChatClient ollamaChatClient(OllamaChatModel ollamaChatModel) {
        return ChatClient.builder(ollamaChatModel).build();
    }


}
