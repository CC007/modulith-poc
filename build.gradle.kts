import groovy.lang.Closure
import org.gradle.api.tasks.testing.logging.TestLogEvent.*
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    kotlin("jvm") version "2.3.0-Beta2"
    kotlin("plugin.spring") version "2.3.0-Beta2"
    id("org.springframework.boot") version "3.5.7"
    id("io.spring.dependency-management") version "1.1.7"
}

group = "com.github.cc007.poc"
version = "0.0.1-SNAPSHOT"
description = "modulith-poc"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(25)
    }
}

kotlin {
    compilerOptions {
        freeCompilerArgs.addAll("-Xjsr305=strict")
    }
}

configurations {
    compileOnly {
        extendsFrom(configurations.annotationProcessor.get())
    }
}
val bytebuddyAgent = configurations.create("bytebuddyAgent")

repositories {
    mavenCentral()
}

extra["springModulithVersion"] = "1.4.4"

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-reflect")
    implementation("org.springframework.modulith:spring-modulith-starter-core")
    developmentOnly("org.springframework.boot:spring-boot-devtools")
    annotationProcessor("org.springframework.boot:spring-boot-configuration-processor")
    testImplementation("org.springframework.boot:spring-boot-starter-test")
    bytebuddyAgent("net.bytebuddy:byte-buddy-agent:1.17.8")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit5")
    testImplementation("org.springframework.modulith:spring-modulith-starter-test")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

}

dependencyManagement {
    imports {
        mavenBom("org.springframework.modulith:spring-modulith-bom:${property("springModulithVersion")}")
    }
}

tasks.withType<KotlinCompile> {
    compilerOptions {
        freeCompilerArgs.add("-Xopt-in=kotlin.uuid.ExperimentalUuidApi")
    }
}

// build.gradle.kts
tasks.withType<Test> {
    jvmArgs("-javaagent:${bytebuddyAgent.resolve().single().absolutePath}")
    useJUnitPlatform()
    testLogging {
        events(FAILED, SKIPPED, PASSED)
        afterSuite(object : Closure<Unit>(null) {
            @Suppress("unused")
            fun doCall(desc: TestDescriptor, result: TestResult) {
                if (desc.parent == null) {
                    val output =
                        "Results: ${result.resultType} (${result.testCount} tests, ${result.successfulTestCount} passed, ${result.failedTestCount} failed, ${result.skippedTestCount} skipped)"
                    val startItem = "|  "
                    val endItem = "  |"
                    val repeatLength = startItem.length + output.length + endItem.length
                    println(
                        "\n" + "-".repeat(repeatLength) + "\n" + startItem + output + endItem + "\n" + "-".repeat(
                            repeatLength
                        )
                    )
                }
            }
        })
    }
}