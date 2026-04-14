package com.example.openAI.poc.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.InMemoryChatMemoryRepository;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MemoryChatClientConfig {

    @Bean
    ChatMemory demoChatMemory() {
        return MessageWindowChatMemory.builder()
                .chatMemoryRepository(new InMemoryChatMemoryRepository())
                .maxMessages(20)
                .build();
    }

    // separate client so /openAI/chat doesnt pick up memory
    @Bean(name = "rememberingChatClient")
    ChatClient rememberingChatClient(ChatClient.Builder builder, ChatMemory demoChatMemory) {
        return builder
                .defaultSystem("You are a concise assistant. Use prior turns in this conversation when relevant.")
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(demoChatMemory).build())
                .build();
    }
}
