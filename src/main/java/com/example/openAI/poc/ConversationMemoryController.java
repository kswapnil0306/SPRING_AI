package com.example.openAI.poc;

import static org.springframework.ai.chat.memory.ChatMemory.CONVERSATION_ID;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/openAI/poc")
public class ConversationMemoryController {

    private final ChatClient rememberingChatClient;

    public ConversationMemoryController(@Qualifier("rememberingChatClient") ChatClient rememberingChatClient) {
        this.rememberingChatClient = rememberingChatClient;
    }

    @GetMapping("/remembering-chat")
    public String rememberingChat(
            @RequestParam String conversationId,
            @RequestParam String message) {
        return rememberingChatClient.prompt()
                .user(message)
                .advisors(spec -> spec.param(CONVERSATION_ID, conversationId))
                .call()
                .content();
    }
}
