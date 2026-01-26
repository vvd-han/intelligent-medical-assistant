package com.vvd;

import com.vvd.bean.ChatMessages;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;

/**
 * @author vvd
 * @description
 * @create 2026-01-26 00:08
 */
@SpringBootTest
public class MongoTest {

    @Autowired
    private MongoTemplate mongoTemplate;

    /**
     * 插入文档
     */
//    @Test
//    public void testInsert() {
//        org.bson.types.ObjectId customId = new org.bson.types.ObjectId();
//        mongoTemplate.insert(new ChatMessages(customId, "聊天记录"));
//    }

    @Test
    public void testInsert2() {
        ChatMessages chatMessages = new ChatMessages();
        chatMessages.setContent("这是测试2");
        mongoTemplate.insert(chatMessages);
    }

    @Test
    public void testFindById(){
        ChatMessages chatMessages = mongoTemplate.findById("6976443e65da9c79de9ee9b6", ChatMessages.class);
        System.out.println(chatMessages);
    }

    @Test
    public void testUpdate(){
        Criteria criteria = Criteria.where("_id").is("6976443e65da9c79de9ee9b6");
        Query query = new Query(criteria);
        Update update = new Update();
        update.set("content", "这是测试更新");
        mongoTemplate.updateFirst(query, update, ChatMessages.class);
    }

    @Test
    public void testUpdate2(){
        Criteria criteria = Criteria.where("_id").is("6976443e65da9c79de9ee999");
        Query query = new Query(criteria);
        Update update = new Update();
        update.set("content", "这是测试更新、第二个");
        mongoTemplate.upsert(query, update, ChatMessages.class);
    }

    @Test
    public void testDelete(){
        Criteria criteria = Criteria.where("_id").is("6976443e65da9c79de9ee999");
        Query query = new Query(criteria);
        mongoTemplate.remove(query, ChatMessages.class);
    }
}
