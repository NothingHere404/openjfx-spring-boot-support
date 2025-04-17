pluginManagement {
    repositories {
        maven(url = "https://maven.aliyun.com/repository/public/")
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositories {
        maven(url = "https://maven.aliyun.com/repository/public")
        mavenCentral()
        mavenLocal()
    }
}

rootProject.name = "openjfx-spring-boot-support"