package com.example.openAI.poc;

import java.util.stream.Collectors;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/openAI/poc")
public class KnowledgeRagController {

    private final ChatClient chatClient;
    private final VectorStore internalKnowledgeStore;

    public KnowledgeRagController(ChatClient.Builder builder, VectorStore internalKnowledgeStore) {
        this.chatClient = builder.build();
        this.internalKnowledgeStore = internalKnowledgeStore;
    }

    @GetMapping("/ask-knowledge")
    public String askKnowledge(@RequestParam String question) {
        var matches = internalKnowledgeStore.similaritySearch(
                SearchRequest.builder()
                        .query(question)
                        .topK(2)
                        .similarityThreshold(0.15)
                        .build());
        String context = matches.stream()
                .map(Document::getText)
                .collect(Collectors.joining("\n---\n"));

        return chatClient.prompt()
                .system("""
                        Answer :
                        """ + context)
                .user(question)
                .call()
                .content();
    }
}
