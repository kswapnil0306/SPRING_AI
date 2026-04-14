package com.example.openAI.poc;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/openAI/poc")
public class StreamingPlaygroundController {

    private final ChatClient chatClient;

    public StreamingPlaygroundController(ChatClient.Builder builder) {
        this.chatClient = builder
                .defaultSystem("Reply in short paragraphs. Do not prefix with role labels.")
                .build();
    }

    // curl -N for chunks
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<String> stream(@RequestParam String topic) {
        return chatClient.prompt()
                .user("Give a brief overview of: " + topic)
                .stream()
                .content();
    }
}
