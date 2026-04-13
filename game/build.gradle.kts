plugins {
    id("java-library") // Pure Kotlin/JVM library (engine has no Android dependencies)
    alias(libs.plugins.jetbrains.kotlin.jvm)
    id("maven-publish")
}

// Library identity (used for versioning and publishing)
group = "com.rekcode.yahtzee"
version = "1.0.0"

java {
    // Keep compatibility aligned with Android-supported JVM versions
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11

    withSourcesJar()
    withJavadocJar()
}

kotlin {
    compilerOptions {
        // Ensures consistent JVM bytecode target
        jvmTarget = org.jetbrains.kotlin.gradle.dsl.JvmTarget.JVM_11
    }
}

publishing {
    publications {
        create<MavenPublication>("release") {
            from(components["java"])

            groupId = "com.rekcode.yahtzee"
            artifactId = "game"
            version = "1.1.0"

            tasks.jar {
                archiveBaseName.set("game")
                archiveVersion.set(version.toString())
            }

            pom {
                name.set("Yahtzee Engine")
                description.set("Fully encapsulated Yahtzee game engine written in Kotlin")
                url.set("https://github.com/rekcode/yahtzee-engine")

                licenses {
                    license {
                        name.set("MIT License")
                        url.set("https://opensource.org/licenses/MIT")
                    }
                }

                developers {
                    developer {
                        id.set("rekcode")
                        name.set("Rekcode")
                    }
                }
            }
        }
    }
}

dependencies {
    // JUnit 4 API
    testImplementation("junit:junit:4.13.2")

    // Force runtime availability (fixes IntelliJ unresolved issue)
    testRuntimeOnly("junit:junit:4.13.2")
}

