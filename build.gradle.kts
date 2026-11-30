plugins {
	java
	id("org.springframework.boot") version "4.2.0"         // https://plugins.gradle.org/plugin/org.springframework.boot
	id("io.spring.dependency-management") version "1.1.7"  // https://plugins.gradle.org/plugin/io.spring.dependency-management
}

group = "com.jordanpaille"
version = "0.0.1-SNAPSHOT"
description = "project for housing-coop"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(25)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	// Spring
	implementation("org.springframework.boot:spring-boot-starter")
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.boot:spring-boot-starter-security")
	implementation("org.springframework.boot:spring-boot-starter-oauth2-resource-server")
	implementation("org.springframework.boot:spring-boot-starter-thymeleaf")
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:3.2.1")
	developmentOnly("org.springframework.boot:spring-boot-devtools")
	implementation("org.commonmark:commonmark:0.33.0")
	implementation("com.googlecode.owasp-java-html-sanitizer:owasp-java-html-sanitizer:20261110.1")

	// Lombok
	compileOnly("org.projectlombok:lombok:1.18.48")
	annotationProcessor("org.projectlombok:lombok:1.18.48")

	// Email Service
	implementation("com.postmarkapp:postmark:1.13.0")

	// db
	implementation("org.springframework.boot:spring-boot-starter-jdbc")
	implementation("org.postgresql:postgresql")
	runtimeOnly("com.h2database:h2")
	implementation("org.springframework.boot:spring-boot-h2console")


	// Test
	testImplementation("org.springframework.boot:spring-boot-starter-test")
	testRuntimeOnly("org.junit.platform:junit-platform-launcher")
	testCompileOnly("org.projectlombok:lombok:1.18.48")
	testAnnotationProcessor("org.projectlombok:lombok:1.18.48")

}

tasks.withType<Test> {
	useJUnitPlatform()
}

val tailwindResourcesDir = layout.buildDirectory.dir("generated/tailwind")
val npmBuildTailwindCommand =
	if (System.getProperty("os.name").startsWith("Windows")) {
		listOf("cmd", "/c", "npm.cmd", "run", "build:css")
	} else {
		listOf("npm", "run", "build:css")
	}

val buildTailwind = tasks.register<Exec>("buildTailwind") {
	inputs.dir("src/main")
	inputs.file("package.json")
	inputs.file("package-lock.json")
	outputs.file(tailwindResourcesDir.map { it.file("static/css/app.min.css") })
	commandLine(npmBuildTailwindCommand)
}

sourceSets {
	main {
		resources.srcDir(tailwindResourcesDir)
	}
}

tasks.named("processResources") {
	dependsOn(buildTailwind)
}

tasks.named<org.springframework.boot.gradle.tasks.run.BootRun>("bootRun") {
	args("--spring.profiles.active=dev")
	sourceResources(sourceSets["main"])
}