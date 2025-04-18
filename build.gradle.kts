import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.tasks.KotlinCompile

plugins {
    `java-library`
    `maven-publish`
    alias(libs.plugins.kotlin)
    alias(libs.plugins.spring.dep.mgr)
    alias(libs.plugins.javamodularity)
    alias(libs.plugins.openjfx)
}

group = "io.gitee.n__n"
version = "1.0.2"

javafx {
    version = libs.versions.javafx.get()
    modules = listOf("javafx.controls")
}

dependencyManagement {
    imports {
        mavenBom("org.springframework.boot:spring-boot-dependencies:3.4.4")
    }
}

dependencies {
    implementation(kotlin("stdlib"))
    implementation("org.jetbrains:annotations")
    implementation("org.slf4j:slf4j-api")

    compileOnly("org.springframework.boot:spring-boot-starter")
    compileOnly("de.saxsys:mvvmfx:1.8.0")
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            groupId = project.group.toString()
            artifactId = project.name
            version = project.version.toString()
        }
    }
}

tasks {
    withType<KotlinCompile> {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_21)
        }
    }
}