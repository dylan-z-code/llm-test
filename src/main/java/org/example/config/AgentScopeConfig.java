package org.example.config;

import io.agentscope.core.ReActAgent;
import io.agentscope.core.model.OpenAIChatModel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * AgentScope 配置类
 *
 * <p>将 Model 和 Agent 核心组件注册为 Spring Bean。</p>
 *
 * <p>注意：ReActAgent 是有状态对象，不能被多线程并发共享。
 * 这里将 Model 注册为单例 Bean，Agent 在每次请求时按需创建。</p>
 */
@Configuration
public class AgentScopeConfig {

    @Bean
    public OpenAIChatModel deepSeekModel(
            @Value("${agentscope.deepseek.api-key}") String apiKey,
            @Value("${agentscope.deepseek.model-name}") String modelName,
            @Value("${agentscope.deepseek.base-url}") String baseUrl) {
        return OpenAIChatModel.builder()
                .apiKey(apiKey)
                .modelName(modelName)
                .baseUrl(baseUrl)
                .build();
    }

    @Bean
    public String agentName(@Value("${agentscope.agent.name}") String name) {
        return name;
    }

    @Bean
    public String agentSysPrompt(@Value("${agentscope.agent.sys-prompt}") String sysPrompt) {
        return sysPrompt;
    }
}
