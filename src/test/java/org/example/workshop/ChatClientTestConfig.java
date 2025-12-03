package org.example.workshop;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class ChatClientTestConfig {

    @Bean
    public ChatClient openAiChatClient_StructuredTest(OpenAiChatModel chatModel) {
        return ChatClient.create(chatModel);
    }

    @Bean
    public ChatClient.Builder openAiChatClient_Builder(OpenAiChatModel chatModel) {
        return ChatClient.builder(chatModel);
    }

}