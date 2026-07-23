import org.gradle.internal.classpath.Instrumented.systemProperty

plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}


tasks.register<Test>("launch") {
    group = "practic"
    useJUnitPlatform {
        includeTags("Smoke")
    }
    systemProperty("env","staging")
}

tasks.named("launch") {
    dependsOn("affterLaunch")

}


tasks.register("affterLaunch"){
    group = "practic"
    println("Test run is over!")
}

tasks.register<Test>("smoke") {
    systemProperty("CIRCUIT", System.getProperty("circuit","DEV"))
    useJUnitPlatform {
        includeTags("Smoke")
    }

}




tasks.test {
    useJUnitPlatform()
}

