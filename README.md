# Walter's Toy Project

Spring Boot 3 + Kotlin + OpenAI 연동 프로젝트

## 📋 개요

이 프로젝트는 Spring Boot 3.5.7과 Kotlin을 기반으로 한 REST API 서버입니다. 
Spring AI를 활용하여 OpenAI Chat API와 연동하며, Spring Cloud OpenFeign을 통해 외부 API 호출 기능을 제공합니다.

## 🛠 기술 스택

- **Spring Boot**: 3.5.7
- **Spring Cloud**: 2025.0.0
- **Spring AI**: 1.0.3
- **Kotlin**: 2.0.21
- **Java**: OpenJDK 21
- **Build Tool**: Gradle (Kotlin DSL)

### 주요 의존성

- **Spring Boot Starter Web** - REST API 서버
- **Spring Boot Starter Actuator** - 헬스 체크 및 모니터링
- **Spring Cloud OpenFeign** - 외부 API 호출
- **Spring AI OpenAI** - OpenAI API 연동
- **Apache Commons Lang3** - 유틸리티

## 📂 프로젝트 구조

```
walter-s_toy/
├── src/
│   ├── main/
│   │   ├── kotlin/
│   │   │   └── com/walter/
│   │   │       ├── Application.kt              # 메인 애플리케이션
│   │   │       ├── config/
│   │   │       │   └── ChatClientConfig.kt     # OpenAI ChatClient 설정
│   │   │       ├── controller/
│   │   │       │   ├── OpenAiController.kt     # OpenAI API 엔드포인트
│   │   │       │   └── dto/
│   │   │       │       ├── Rest.kt             # 공통 응답 래퍼
│   │   │       │       └── request/
│   │   │       │           ├── OpenAiChatRequest.kt
│   │   │       │           └── OpenAiChatResponse.kt
│   │   │       └── service/
│   │   │           └── OpenAiService.kt        # OpenAI 비즈니스 로직
│   │   └── resources/
│   │       └── application.yml                 # 애플리케이션 설정
│   └── test/
├── build.gradle.kts                            # Gradle 빌드 스크립트
└── settings.gradle.kts                         # 프로젝트 설정
```

## 🚀 시작하기

### 사전 요구사항

- JDK 21 이상
- Gradle 8.x 이상

### 환경 설정

`src/main/resources/application.yml` 파일에 OpenAI API 키를 설정해야 합니다:

```yaml
spring:
  ai:
    openai:
      api-key: ${OPENAI_API_KEY}  # 환경 변수로 설정
```

또는 환경 변수로 설정:

```bash
export OPENAI_API_KEY=your-api-key-here
```

### 빌드

```bash
./gradlew build
```

### 실행

```bash
./gradlew bootRun
```

또는 JAR 파일로 실행:

```bash
java -jar build/libs/walter-toy-0.0.1-SNAPSHOT.jar
```

애플리케이션은 기본적으로 `http://localhost:8080`에서 실행됩니다.

## 📡 API 사용법

### OpenAI Chat API

**엔드포인트**: `POST /open-ai/request`

**요청 예시**:

```bash
curl -X POST http://localhost:8080/open-ai/request \
  -H "Content-Type: application/json" \
  -d '{
    "prompt": "안녕하세요, Spring AI에 대해 설명해주세요."
  }'
```

**응답 예시**:

```json
{
  "timeStamp": "2025-10-30T12:34:56.789",
  "data": {
    "completion": "Spring AI는 Spring 프레임워크에서 AI 기능을 쉽게 통합할 수 있도록 도와주는 라이브러리입니다..."
  }
}
```

## 🏗 주요 구성 요소

### 1. ChatClientConfig
- Spring AI의 `ChatClient` 빈을 생성하고 관리
- OpenAI API와의 통신을 위한 클라이언트 설정

### 2. OpenAiService
- `ChatClient`를 사용하여 OpenAI Chat API 호출
- 사용자 메시지를 처리하고 AI 응답을 반환

### 3. OpenAiController
- REST API 엔드포인트 제공
- 요청/응답 처리 및 검증

### 4. Rest DTO
- 모든 API 응답을 일관된 형태로 래핑
- 타임스탬프와 데이터를 포함한 표준 응답 구조

## ⚙️ 설정

애플리케이션 설정은 `src/main/resources/application.yml`에서 관리합니다:

```yaml
spring:
  application:
    name: walter-toy
  ai:
    chat:
      client:
        enabled: true

server:
  port: 8080

feign:
  client:
    config:
      default:
        connectTimeout: 5000
        readTimeout: 5000
        loggerLevel: basic
```

## 🔍 모니터링

Spring Actuator를 통해 애플리케이션 상태를 확인할 수 있습니다:

```bash
# 헬스 체크
curl http://localhost:8080/actuator/health

# 기타 actuator 엔드포인트
curl http://localhost:8080/actuator
```

## 📝 개발 가이드

### Kotlin + Spring Boot 개발 팁

1. **Data Class 활용**: DTO는 Kotlin의 data class를 사용하여 간결하게 작성
2. **생성자 주입**: 컨트롤러와 서비스는 생성자 주입 방식 사용
3. **Null Safety**: Kotlin의 null safety 기능을 활용한 안전한 코드 작성

### OpenFeign 사용 예시

```kotlin
@FeignClient(name = "example-client", url = "https://api.example.com")
interface ExampleClient {
    @GetMapping("/endpoint")
    fun getData(): ResponseData
}
```

## 🧪 테스트

```bash
./gradlew test
```

## 📦 빌드 결과물

빌드 후 생성되는 JAR 파일:
- `build/libs/walter-toy-0.0.1-SNAPSHOT.jar`

## 📄 라이선스

이 프로젝트는 개인 학습 및 실험 목적으로 제작되었습니다.

## 👨‍💻 작성자

Walter
