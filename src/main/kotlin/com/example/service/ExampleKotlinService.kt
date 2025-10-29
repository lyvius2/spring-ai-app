package com.example.service

import org.springframework.stereotype.Service

/**
 * Kotlin으로 작성된 서비스 예시
 * Java 서비스와 함께 사용 가능
 */
@Service
class ExampleKotlinService(
    private val javaService: ExampleJavaService
) {
    
    fun processWithJavaService(data: String): String {
        // Java 서비스 호출
        return javaService.processData(data)
    }
    
    fun processData(input: String): String {
        return "Processed in Kotlin: $input"
    }
    
    fun calculateSum(vararg numbers: Int): Int {
        return numbers.sum()
    }
}

