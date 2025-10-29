package com.example.service;

import org.springframework.stereotype.Service;

/**
 * Java로 작성된 서비스 예시
 * Kotlin과 혼용 가능
 */
@Service
public class ExampleJavaService {
    
    public String processData(String input) {
        return "Processed in Java: " + input;
    }
    
    public int calculate(int a, int b) {
        return a + b;
    }
}

