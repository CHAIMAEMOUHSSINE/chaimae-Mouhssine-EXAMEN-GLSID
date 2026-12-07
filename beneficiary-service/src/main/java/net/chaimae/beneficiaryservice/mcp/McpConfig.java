package net.chaimae.beneficiaryservice.mcp;

import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class McpConfig {

    @Bean
    public ToolCallbackProvider beneficiaryToolProvider(
            BeneficiaryTools beneficiaryTools) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(beneficiaryTools)
                .build();
    }
}