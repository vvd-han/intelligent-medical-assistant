package com.vvd.store;

import com.vvd.bean.ChatMessages;
import dev.langchain4j.data.message.ChatMessage;
import dev.langchain4j.data.message.ChatMessageDeserializer;
import dev.langchain4j.data.message.ChatMessageSerializer;
import dev.langchain4j.store.memory.chat.ChatMemoryStore;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Component;

/**
 * @author vvd
 * @description
 * @create 2026-01-26 11:38
 */
@Component
public class MongoChatMemoryStore implements ChatMemoryStore {

  @Autowired private MongoTemplate mongoTemplate;

  @Override
  public List<ChatMessage> getMessages(Object memoryId) {
    Criteria criteria = Criteria.where("memoryId").is(memoryId);
    Query query = new Query(criteria);

    ChatMessages chatMessages =
        mongoTemplate.findOne(query, ChatMessages.class);

    if (chatMessages == null) {
      return new LinkedList<>();
    }
    String content = chatMessages.getContent(); // json
    return ChatMessageDeserializer.messagesFromJson(content);
  }

  @Override
  public void updateMessages(Object memoryId, List<ChatMessage> list) {
    Criteria criteria = Criteria.where("memoryId").is(memoryId);
    Query query = new Query(criteria);
    Update update = new Update();

    update.set("content", ChatMessageSerializer.messagesToJson(list));
    mongoTemplate.upsert(query, update, ChatMessages.class);
  }

  @Override
  public void deleteMessages(Object memoryId) {
    Criteria criteria = Criteria.where("memoryId").is(memoryId);
    Query query = new Query(criteria);
    mongoTemplate.remove(query, ChatMessages.class);
  }
}
