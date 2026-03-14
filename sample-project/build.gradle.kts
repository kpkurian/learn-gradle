plugins {
    application
    java
    jacoco
}

repositories {
    mavenCentral()
}

dependencies {
    implementation("com.google.guava:guava:33.4.8-jre")
    testImplementation("org.junit.jupiter:junit-jupiter:5.12.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass.set("com.example.App")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("hello") {
    group = "learning"
    description = "Print a hello message for Gradle practice"
    doLast {
        println("Hello, Gradle learner!")
    }
}
