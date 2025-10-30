package com.walter.controller

import com.walter.controller.dto.Rest
import com.walter.controller.dto.request.OpenAiChatRequest
import com.walter.controller.dto.request.OpenAiChatResponse
import com.walter.service.OpenAiService
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RestController

@RestController
class OpenAiController (
    val openAiService: OpenAiService
) {
    @PostMapping("/open-ai/request")
    fun getOpenAiResponse(@RequestBody openAiChatRequest: OpenAiChatRequest) : Rest<OpenAiChatResponse> {
        val openAiResponse: OpenAiChatResponse = openAiService.getChatCompletion(openAiChatRequest.prompt)
        return Rest.ok(openAiResponse)
    }
}