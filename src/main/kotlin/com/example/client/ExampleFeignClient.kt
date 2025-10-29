package com.example.client

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable

/**
 * OpenFeign 사용 예시
 * 
 * @FeignClient의 name은 클라이언트 이름
 * url은 실제 호출할 API의 base URL
 */
@FeignClient(
    name = "example-client",
    url = "\${example.api.url:https://jsonplaceholder.typicode.com}"
)
interface ExampleFeignClient {
    
    @GetMapping("/posts/{id}")
    fun getPost(@PathVariable id: Long): PostResponse
    
    @GetMapping("/posts")
    fun getAllPosts(): List<PostResponse>
}

data class PostResponse(
    val userId: Long,
    val id: Long,
    val title: String,
    val body: String
)

