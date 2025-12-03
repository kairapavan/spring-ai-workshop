package org.example.workshop;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.anthropic.AnthropicChatModel;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.client.advisor.vectorstore.QuestionAnswerAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringAiWorkshopApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringAiWorkshopApplication.class, args);
    }

    @Bean
    public ChatClient openAiChatClient(OpenAiChatModel chatModel) {
        return ChatClient.create(chatModel);
    }

    @Bean
    public ChatClient openAiChatClient_WithMemory(OpenAiChatModel chatModel, ChatMemory chatMemory) {
        ChatClient.Builder builder = ChatClient.builder(chatModel);
        return builder
                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
                .build();
    }

    @Bean
    public ChatClient openAiChatClient_Temperature(OpenAiChatModel chatModel) {
        ChatClient.Builder builder = ChatClient.builder(chatModel);
        return builder
                .defaultOptions(OpenAiChatOptions.builder().temperature(0.1d).build())
                .build();
    }

    @Bean
    public ChatClient openAiChatClient_WithVectorStore(OpenAiChatModel chatModel, VectorStore vectorStore) {
        ChatClient.Builder builder = ChatClient.builder(chatModel);
        return builder
                .defaultAdvisors(new QuestionAnswerAdvisor(vectorStore)) // Similarity Search
                .build();
    }

    @Bean
    public ChatClient anthropicChatClient(AnthropicChatModel chatModel) {
        return ChatClient.create(chatModel);
    }

}
