plugins {
    application
    java
}

group = "aoc"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:6.1.3")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<JavaCompile>().configureEach {
    options.release.set(21)
    options.encoding = "UTF-8"
}

tasks.test {
    useJUnitPlatform()
    workingDir = rootDir
}

application {
    mainClass.set("aoc.Runner")
}

tasks.named<JavaExec>("run") {
    workingDir = rootDir
}

tasks.register<JavaExec>("newDay") {
    group = "advent of code"
    description = "Create a day class, test, and example file. Usage: ./gradlew newDay -Pday=2"
    classpath = sourceSets.main.get().runtimeClasspath
    mainClass.set("aoc.tool.NewDay")
    workingDir = rootDir
    val day = providers.gradleProperty("day").orNull
    val year = providers.gradleProperty("year").orElse("2026").get()
    if (!day.isNullOrBlank()) {
        args(year, day)
    }
    dependsOn(tasks.named("classes"))
}
