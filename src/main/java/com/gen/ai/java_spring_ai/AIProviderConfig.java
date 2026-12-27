package com.gen.ai.java_spring_ai;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vertexai.gemini.VertexAiGeminiChatModel;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnJava;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIProviderConfig {

    @Bean
    @ConditionalOnProperty(prefix = "app.ai", name = "provider" , havingValue = "openai")
    ChatClient openAIChatClient(OpenAiChatModel openAiChatModel){
        return ChatClient.builder(openAiChatModel).build();
    }

    @Bean
   @ConditionalOnProperty(prefix = "app.ai", name = "provider", havingValue = "vertexai" , matchIfMissing = true)
    ChatClient vertexAIChatModel(VertexAiGeminiChatModel vertexAiGeminiChatModel){
        return ChatClient.builder(vertexAiGeminiChatModel).build();
    }


}
