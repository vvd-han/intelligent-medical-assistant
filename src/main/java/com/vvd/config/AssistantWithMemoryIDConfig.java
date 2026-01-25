package com.vvd.config;

import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.store.memory.chat.InMemoryChatMemoryStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author vvd
 * @description
 * @create 2026-01-25 11:09
 */
@Configuration
public class AssistantWithMemoryIDConfig {

    @Bean
    public ChatMemoryProvider chatMemoryProvider() {
        return memoryId -> MessageWindowChatMemory.builder()
                                                  .id(memoryId)
                                                  .maxMessages(10)
                                                  .chatMemoryStore(new InMemoryChatMemoryStore())
                                                  .build();
    }
}
