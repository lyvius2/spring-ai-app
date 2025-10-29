package com.example.controller

import com.example.client.ExampleFeignClient
import com.example.client.PostResponse
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/examples")
class ExampleController(
    private val exampleFeignClient: ExampleFeignClient
) {
    
    @GetMapping("/posts/{id}")
    fun getPost(@PathVariable id: Long): PostResponse {
        return exampleFeignClient.getPost(id)
    }
    
    @GetMapping("/posts")
    fun getAllPosts(): List<PostResponse> {
        return exampleFeignClient.getAllPosts()
    }
    
    @GetMapping("/health")
    fun health(): Map<String, String> {
        return mapOf("status" to "UP", "message" to "Application is running!")
    }
}

