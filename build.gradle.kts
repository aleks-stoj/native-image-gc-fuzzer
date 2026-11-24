plugins {
    id("java")
    id("org.graalvm.buildtools.native") version "1.1.18"
}

group = "jku.stojanovic"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

graalvmNative {
    binaries {
        named("main") {
            imageName.set("my-application")
            mainClass.set("application.Main")
            buildArgs.add("--no-fallback")
        }
    }
}


tasks.test {
    useJUnitPlatform()
}