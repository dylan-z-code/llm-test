package org.example.agent;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.message.Msg;
import io.agentscope.core.model.OpenAIChatModel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/**
 * DeepSeek Agent 服务封装
 *
 * <p>每次请求创建独立的 ReActAgent 实例（Agent 有状态，不可并发共享），
 * Model 为单例 Bean 共享复用。</p>
 */
@Service
public class DeepSeekAgent {

    private static final Logger log = LoggerFactory.getLogger(DeepSeekAgent.class);

    private final OpenAIChatModel model;
    private final String agentName;
    private final String agentSysPrompt;

    public DeepSeekAgent(OpenAIChatModel deepSeekModel,
                         @Qualifier("agentName") String agentName,
                         @Qualifier("agentSysPrompt") String agentSysPrompt) {
        this.model = deepSeekModel;
        this.agentName = agentName;
        this.agentSysPrompt = agentSysPrompt;
    }

    /**
     * 与 Agent 对话
     *
     * @param userMessage 用户消息
     * @return Agent 回复文本
     */
    public String chat(String userMessage) {
        log.info("收到用户消息: {}", userMessage);

        // 每次请求创建新的 Agent 实例（有状态，不可并发共享）
        ReActAgent agent = ReActAgent.builder()
                .name(agentName)
                .model(model)
                .sysPrompt(agentSysPrompt)
                .build();

        Msg userMsg = Msg.builder()
                .name("user")
                .textContent(userMessage)
                .build();

        Msg response = agent.call(userMsg).block();

        String answer = response.getTextContent();
        log.info("Agent 回复: {}", answer);

        // 输出 Token 用量
        if (response.getChatUsage() != null) {
            log.info("Token 用量 - 输入: {}, 输出: {}",
                    response.getChatUsage().getInputTokens(),
                    response.getChatUsage().getOutputTokens());
        }

        return answer;
    }
}
