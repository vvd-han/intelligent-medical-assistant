package com.vvd.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.spring.AiService;
import dev.langchain4j.service.spring.AiServiceWiringMode;

/**
 * @author vvd
 * @description
 * @create 2026-01-25 10:58
 */
@AiService(wiringMode = AiServiceWiringMode.EXPLICIT,
        chatModel = "qwenChatModel",
        chatMemoryProvider = "chatMemoryProvider")
public interface AssistantWithMemoryID {
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
}
