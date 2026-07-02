package cn.itcast.service;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ChatServiceTest {

    @Resource
    ChatService chatService;

    @Test
    public void testChat() {
        // chatService.chat("讲一个笑话");
        // chatService.chat("java是什么");
    }
}