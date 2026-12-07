package net.chaimae.transferservice.mcp;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider transferToolProvider(
            TransferTools transferTools) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(transferTools)
                .build();
    }
}