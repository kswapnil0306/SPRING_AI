package com.example.openAI.poc.config;

import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RagBootstrapConfig {

    @Bean
    VectorStore internalKnowledgeStore(EmbeddingModel embeddingModel) {
        return SimpleVectorStore.builder(embeddingModel).build();
    }

    @Bean
    ApplicationRunner loadInternalSnippets(VectorStore internalKnowledgeStore) {
        return args -> internalKnowledgeStore.add(List.of(
                new Document("Refunds: standard purchases are refunded within 10 business days after approval.",
                        Map.of("topic", "billing")),
                new Document("On-call: engineers carry the pager one week at a time; handoff is Monday 09:00 UTC.",
                        Map.of("topic", "operations")),
                new Document("Security: company laptops must encrypt disks and use the approved MDM profile.",
                        Map.of("topic", "security"))));
    }
}
