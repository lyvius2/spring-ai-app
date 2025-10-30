package com.walter.service

import com.walter.controller.dto.request.OpenAiChatResponse
import org.apache.commons.lang3.StringUtils
import org.springframework.ai.chat.client.ChatClient
import org.springframework.ai.chat.messages.UserMessage
import org.springframework.stereotype.Service

@Service
class OpenAiService (
    var openAiChatClient: ChatClient
) {
    fun getChatCompletion(userComment: String) : OpenAiChatResponse {
        val message = UserMessage.builder().text(userComment).build()
        val completion = openAiChatClient.prompt()
            .messages(listOf(message))
            .call()
            .content() ?: StringUtils.EMPTY
        return OpenAiChatResponse(completion)
    }
}