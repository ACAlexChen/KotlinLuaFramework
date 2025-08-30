plugins {
  kotlin("jvm") version "2.2.0"
}

group = "net.ac-official"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  testImplementation(kotlin("test"))
  // https://mvnrepository.com/artifact/org.luaj/luaj-jse
  implementation("org.luaj:luaj-jse:3.0.1")
  // https://mvnrepository.com/artifact/org.jetbrains.kotlinx/kotlinx-serialization-core
  implementation("org.jetbrains.kotlinx:kotlinx-serialization-core:1.9.0")
  // https://mvnrepository.com/artifact/org.jetbrains.kotlinx/kotlinx-serialization-json
  implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.9.0")
}

tasks.test {
  useJUnitPlatform()
}
kotlin {
  jvmToolchain(22)
}