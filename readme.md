# Redis Demo with Spring Boot

A minimal Spring Boot project demonstrating integration with **Redis** using simple `POST` and `GET` APIs.

---

## 🚀 Steps to Create Project

### 1. Generate a Spring Boot project

Use [Spring Initializr](https://start.spring.io) and select:
- Project: **Gradle (Kotlin DSL)**
- Language: **Java**
- Spring Boot: `3.3.x`
- Dependencies:
    - **Spring Web**
    - **Spring Data Redis**

### 2. Add Redis dependency

In `build.gradle.kts`:

```kotlin
implementation("org.springframework.boot:spring-boot-starter-data-redis")
```

### 3. Configure Redis connection

In `application.yml`:

```yaml
spring:
  redis:
    host: localhost
    port: 6379
```

### 4. Start Redis using Docker

```bash
docker run --name redis -p 6379:6379 redis
```

### 5. Run the Spring Boot application

```bash
./gradlew bootRun
```

## 🔥 API Usage

### 1. Store a value (POST)

```bash
curl -X POST "http://localhost:8080/api/cache/put?key=user1&value=Aftab"
```

### 2. Retrieve a value (GET)

```bash
curl "http://localhost:8080/api/cache/get?key=user1"
```

## ✅ That's all — minimal setup for Spring Boot + Redis with GET and POST.