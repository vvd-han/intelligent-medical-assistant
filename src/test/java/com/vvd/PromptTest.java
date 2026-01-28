package com.vvd;

import com.vvd.assistant.AssistantWithMemoryID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * @author vvd
 * @description
 * @create 2026-01-28 22:00
 */

@SpringBootTest
public class PromptTest {

    @Autowired
    private AssistantWithMemoryID assistantWithMemoryID;

    @Test
    public void testSystemMessage() {
        String answer = assistantWithMemoryID.chat(5, "今天几号");
        System.out.println(answer);
    }
}
