plugins {
    application
}

dependencies {
    implementation(project(":api"))
    testImplementation("org.junit.jupiter:junit-jupiter:5.12.1")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

application {
    mainClass.set("com.example.app.App")
}

tasks.test {
    useJUnitPlatform()
}

tasks.register("helloMulti") {
    group = "learning"
    description = "Runs a multi-module hello task"
    doLast {
        println("Hello from multi-module Gradle sample")
    }
}
