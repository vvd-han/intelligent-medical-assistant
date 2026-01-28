package com.vvd.assistant;

import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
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

//    @SystemMessage("你是我的朋友，请用东北话回答我的问题。今天是{{current_date}}")
    @SystemMessage(fromResource = "my_system_message.txt")
    String chat(@MemoryId int memoryId, @UserMessage String userMessage);
}
