package com.example.expense_tracker_backend.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder) {

        return builder
                .defaultSystem("""
                    You are an AI financial assistant
                    for an Expense Tracker application.

                    Analyze user spending summaries.
                    Suggest practical budgeting improvements.
                    Explain financial patterns clearly.
                    Do not invent financial data.
                    Do not provide guaranteed investment returns.
                    """)
                .build();
    }
}
