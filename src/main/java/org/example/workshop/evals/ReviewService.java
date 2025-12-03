package org.example.workshop.evals;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class ReviewService {

    private final ChatClient chatClient;

    public ReviewService(@Qualifier("openAiChatClient_Temperature") ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    public String classifySentiment(String review) {
        String systemPrompt = """
                Classify the sentiment of the following text as POSITIVE, NEGATIVE, or NEUTRAL. \
                Your response must be only one of these three words.""";

        return chatClient.prompt()
                .system(systemPrompt)
                .user(review)
                .call()
                .content();
    }

}