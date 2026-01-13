plugins {
    id("java")
    id("org.springframework.boot") version ("3.5.7")
    id("io.spring.dependency-management") version "1.1.7"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // Spring 関係
    implementation("org.springframework.boot:spring-boot-starter-web")
    // Thymeleaf（HTMLテンプレートエンジン）
    implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
    // Jakarta Servlet API
    compileOnly("jakarta.servlet:jakarta.servlet-api:6.0.0")

    // LangChain4j
    implementation("dev.langchain4j:langchain4j:0.35.0")
    // OpenAI Integration
    implementation("dev.langchain4j:langchain4j-open-ai:0.35.0")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation(platform("org.junit:junit-bom:5.10.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}