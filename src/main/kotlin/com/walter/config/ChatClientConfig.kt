package com.walter.config

import org.springframework.ai.chat.client.ChatClient
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration

@Configuration
class ChatClientConfig {
    @Bean
    fun openAiChatClient(builder: ChatClient.Builder) : ChatClient {
        return builder.build()
    }
}