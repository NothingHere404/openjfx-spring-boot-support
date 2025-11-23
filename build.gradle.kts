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
version = "4.0.0"

java {
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin{
    compilerOptions{
        jvmTarget = JvmTarget.JVM_21
    }
}

javafx {
    version = libs.versions.javafx.get()
    modules = listOf("javafx.controls")
}

dependencyManagement {
    imports {
        mavenBom(libs.org.springframework.boot.spring.boot.starter.dependencies.get().toString())
    }
}

dependencies {
    implementation("org.jetbrains.kotlin:kotlin-stdlib")
    implementation("org.jetbrains:annotations:26.0.2")
    implementation("org.slf4j:slf4j-api")

    compileOnly(libs.org.springframework.boot.spring.boot.starter)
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
