/*
 *  Copyright 2026 CNM Ingenuity, Inc.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
import org.gradle.api.tasks.testing.logging.TestLogEvent
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.dokka)
    application
    jacoco
}

val javaVersion = libs.versions.java.get().toInt()

require(Runtime.version().feature() >= javaVersion) {
    "This project requires JDK $javaVersion or newer; " +
        "the current JDK is ${Runtime.version()}."
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.valueOf("JVM_$javaVersion")
    }
}

application {
    mainClass = providers.gradleProperty("mainClass")
    applicationDefaultJvmArgs = listOf(
        "--enable-native-access=ALL-UNNAMED"
    )
}

dependencies {
    compileOnly(libs.jspecify)
    implementation(libs.jansi)
    testImplementation(libs.kotlin.test)
    testImplementation(libs.junit.aggregator)
    testRuntimeOnly(libs.junit.engine)
    testRuntimeOnly(libs.junit.platform)
}

tasks.withType<JavaCompile> {
    options.release = javaVersion
}

tasks.withType<Javadoc> {
    with(options as StandardJavadocDocletOptions) {
        links("https://docs.oracle.com/en/java/javase/$javaVersion/docs/api/")
    }
}

dokka {
    dokkaSourceSets.named("main") {
        includes.from(
            "src/main/kotlin/edu/cnm/deepdive/wythoff/package.md",
            "src/main/kotlin/edu/cnm/deepdive/wythoff/controller/package.md",
            "src/main/kotlin/edu/cnm/deepdive/wythoff/model/package.md",
            "src/main/kotlin/edu/cnm/deepdive/wythoff/strategy/package.md",
            "src/main/kotlin/edu/cnm/deepdive/wythoff/view/package.md",
        )
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
    testLogging {
        events(TestLogEvent.FAILED, TestLogEvent.SKIPPED, TestLogEvent.PASSED)
    }
    jvmArgs("--enable-native-access=ALL-UNNAMED")
}

tasks.test {
    finalizedBy(tasks.jacocoTestReport)
}

tasks.jacocoTestReport {
    dependsOn(tasks.test)
}

tasks.named<JavaExec>("run") {
    standardInput = System.`in`
}
