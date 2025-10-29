# Walter's Toy Project

Spring Boot 3 + Kotlin/Java 혼용 프로젝트

## 기술 스택

- **Spring Boot**: 3.3.5
- **Spring Cloud**: 2023.0.3
- **Kotlin**: 2.0.21
- **Java**: OpenJDK 21
- **Build Tool**: Gradle (Kotlin DSL)
- **의존성**: Spring Cloud OpenFeign

## 프로젝트 구조

```
walter's_toy/
├── src/
│   ├── main/
│   │   ├── kotlin/        # Kotlin 소스 코드
│   │   ├── java/          # Java 소스 코드
│   │   └── resources/     # 설정 파일
│   └── test/
│       ├── kotlin/
│       └── java/
├── build.gradle.kts       # Gradle 빌드 스크립트
└── settings.gradle.kts    # 프로젝트 설정
```

## 실행 방법

### 빌드
```bash
./gradlew build
```

### 실행
```bash
./gradlew bootRun
```

또는

```bash
java -jar build/libs/walter-toy-0.0.1-SNAPSHOT.jar
```

## OpenFeign 사용 예시

```kotlin
@FeignClient(name = "example-client", url = "https://api.example.com")
interface ExampleClient {
    
    @GetMapping("/endpoint")
    fun getData(): ResponseData
}
```

## 설정

애플리케이션 설정은 `src/main/resources/application.yml`에서 관리합니다.

