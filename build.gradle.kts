plugins {
	kotlin("jvm") version "2.5.0"
	id("io.ktor.plugin") version "3.6.2"
	application
}

group = "dev.uraxys.idleclient"
version = "1.0"

repositories {
	mavenCentral()
}

dependencies {
	testImplementation(kotlin("test"))

	// Log4j2
	implementation("org.apache.logging.log4j:log4j-core:2.25.6")
	implementation("org.apache.logging.log4j:log4j-api:2.25.6")
	runtimeOnly("org.apache.logging.log4j:log4j-slf4j2-impl:2.24.0")

	// Kotlin reflection & coroutines
	implementation(kotlin("reflect"))
	implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.1")

	// Ktor
	implementation("io.ktor:ktor-server-core:3.6.2")
	implementation("io.ktor:ktor-server-websockets:3.6.2")
	implementation("io.ktor:ktor-server-netty:3.6.2")
	implementation("io.ktor:ktor-network-tls-certificates:3.6.2")

	// Netty
	implementation("io.netty:netty-all:4.2.22.Final")

	// Jackson
	implementation(platform("tools.jackson:jackson-bom:3.3.0"))
	implementation("tools.jackson.core:jackson-databind")
	implementation("tools.jackson.module:jackson-module-kotlin")
}

application {
	mainClass.set("dev.uraxys.idleclient.MainKt")
}


tasks.test {
	useJUnitPlatform()
}
kotlin {
	jvmToolchain(21)
}