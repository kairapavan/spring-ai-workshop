package org.example.workshop.tools.retrieval.date;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DateTimeController {

    private final ChatClient chatClient;

    public DateTimeController(@Qualifier("openAiChatClient") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/tools/retrieve")
    public String tools() {
        return chatClient.prompt()
                .user("What is day after tomorrow's date?")
                .tools(new DateTimeTools())
                .call()
                .content();
    }

}
