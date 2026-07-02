package cn.itcast.service;

/**
 * @Description ChatService1
 * @Author WangKe
 * @Date 2026-07-01  下午 5:36
 */
public interface ChatService1 {
    /**
     * 普通聊天
     *
     * @param question 用户提问
     * @return 大模型的回答
     */
    String chat(String question,String sessionId);
}
