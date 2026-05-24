package org.example.controller;

import org.example.agent.DeepSeekAgent;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

/**
 * 聊天接口
 *
 * <p>提供 RESTful API 供外部调用 Agent 对话能力。</p>
 */
@RestController
@RequestMapping("/api/chat")
public class ChatController {

    private final DeepSeekAgent deepSeekAgent;

    public ChatController(DeepSeekAgent deepSeekAgent) {
        this.deepSeekAgent = deepSeekAgent;
    }

    /**
     * 与 Agent 对话
     *
     * @param request 请求体，包含 message 字段
     * @return 包含 answer 字段的响应
     */
    @PostMapping
    public Map<String, String> chat(@RequestBody Map<String, String> request) {
        String message = request.get("message");
        String answer = deepSeekAgent.chat(message);
        return Map.of("answer", answer);
    }
}
