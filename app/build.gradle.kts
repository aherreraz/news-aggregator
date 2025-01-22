plugins {
    java
    jacoco
    alias(libs.plugins.lombok)
    alias(libs.plugins.spotless)
    alias(libs.plugins.spring.boot)
    alias(libs.plugins.docker.compose)
}

group = "com.aherreraz.javanews"
version = "1.0.1"

repositories {
    mavenCentral()
}

val mockitoAgent = configurations.create("mockitoAgent")
dependencies {
    // Spring Boot
    implementation(platform(libs.spring.boot))
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    implementation("org.springframework.boot:spring-boot-starter-security")

    // JWT
    implementation("io.jsonwebtoken:jjwt-api:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-impl:0.11.5")
    runtimeOnly("io.jsonwebtoken:jjwt-jackson:0.11.5")

    // MapStruct
    implementation(libs.mapstruct)
    annotationProcessor(libs.mapstruct.processor)

    // Database
    runtimeOnly("org.postgresql:postgresql")

    // Documentation
    implementation(libs.springdoc)

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testImplementation("io.rest-assured:rest-assured")
    testImplementation(libs.mockito)
    mockitoAgent(libs.mockito) { isTransitive = false }
}

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

spotless {
    java {
        target("src/**/*.java")
        palantirJavaFormat()
    }
}

dockerCompose {
    setProjectName(project.parent?.name)
}

tasks {
    test {
        useJUnitPlatform()
        jvmArgs("-javaagent:${mockitoAgent.asPath}")
        finalizedBy(jacocoTestCoverageVerification)
    }
    jacocoTestCoverageVerification {
        dependsOn(jacocoTestReport)
        violationRules {
            rule {
                limit {
                    minimum = "0.40".toBigDecimal()
                }
            }
        }
    }
    check {
        dependsOn(spotlessCheck)
    }
    composeBuild {
        dependsOn(bootJar)
    }
}