package com.vvd.config;

import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author vvd
 * @description
 * @create 2026-01-24 16:48
 */
@Configuration
public class AssistantWithMemoryConfig {

    @Bean
    public ChatMemory chatMemory() {

        return MessageWindowChatMemory.withMaxMessages(10);

    }
}
