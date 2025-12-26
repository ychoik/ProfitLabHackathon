import net.ltgt.gradle.errorprone.errorprone

plugins {
    java
    id("org.springframework.boot") version "3.5.6"
    id("io.spring.dependency-management") version "1.1.7"
    id("net.ltgt.errorprone") version "4.1.0"
    id("io.freefair.lombok") version "8.4"
    id("org.flywaydb.flyway") version "11.19.1"
}
val springAiVersion by extra("1.1.2")

group = "com.open.backend"
description = "backend baseline"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter")

    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-validation")

    // springdoc-openapi
    implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.8.10")

    runtimeOnly("org.postgresql:postgresql")

    // flyway
    implementation("org.flywaydb:flyway-core")
    implementation("org.flywaydb:flyway-database-postgresql")

    // spring-ai
    // Qdrant Vector Store
    implementation("org.springframework.ai:spring-ai-starter-vector-store-qdrant")
    implementation("org.springframework.ai:spring-ai-advisors-vector-store")
    implementation("org.springframework.ai:spring-ai-starter-model-openai")

    // jspecify
    compileOnly("org.jspecify:jspecify:1.0.0")
    errorprone("com.google.errorprone:error_prone_core:2.37.0")
    errorprone("com.uber.nullaway:nullaway:0.12.6")

    // jpa querydsl
    implementation("org.springframework.boot:spring-boot-starter-data-jpa")
    annotationProcessor("io.github.openfeign.querydsl:querydsl-apt:6.1:jakarta")
    implementation("io.github.openfeign.querydsl:querydsl-jpa:6.1")

    // qr code
    implementation("com.google.zxing:core:3.5.4")
    implementation("com.google.zxing:javase:3.5.4")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.ai:spring-ai-bom:$springAiVersion")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}

springBoot {
    buildInfo()
}

tasks.withType<JavaCompile>().configureEach {
    options.errorprone {
        disableAllChecks.set(true)
        option("NullAway:OnlyNullMarked", "true")
        error("NullAway")
    }
}

buildscript {
    dependencies {
        classpath("org.postgresql:postgresql:42.7.3")
        classpath("org.flywaydb:flyway-database-postgresql:11.19.1")
    }
}

flyway {
    url = "jdbc:postgresql://localhost:10067/baseline"
    user = "postgres"
    password = "postgres"
    baselineVersion = "0.0.0"
    outOfOrder = false
    locations = arrayOf("filesystem:src/main/resources/db/migration")
    baselineOnMigrate = true
    cleanDisabled = false
    validateOnMigrate = true
}
