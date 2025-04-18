# 适用于Open Java Fx 的 Spring Boot 支持包

---

[![](https://www.jitpack.io/v/com.gitee.n__n/openjfx-spring-boot-support.svg)](https://www.jitpack.io/#com.gitee.n__n/openjfx-spring-boot-support)

此项目是适用于 Open JavaFx 的 SpringBoot 支持包。它允许你使用Spring管理JavaFx组件，提供了与mvvmfx集成支持。

## Maven坐标

---

发布包可以在[JitPack](https://jitpack.io/)上找到.
```xml
<!-- Add repositories to pom.xml -->
<repositories>
    <repository>
        <id>jitpack.io</id>
        <url>https://jitpack.io</url>
    </repository>
</repositories>

<!-- Add the dependency -->
<dependency>
    <groupId>com.gitee.n__n</groupId>
    <artifactId>openjfx-spring-boot-support</artifactId>
    <version>1.0.0</version>
</dependency>
```

## 入门

---

### 环境要求

- JDK 21 或更高版本
- Spring Boot 3.4.4 或更高版本

### 示例代码
```java
// 添加单独启动类,在jdk中不包含JavaFx模块时需要使用独立启动类启动程序
public class HelloLauncher {
    public static void main(String[] args) {
        Application.launch(HelloApplication.class, args);
    }
}

//
@MapperScan("io.gitee.nn.jfxdemo.mapper")
@SpringBootApplication
public class HelloApplication extends MvvmSpringBootJfxApplication {
    @Override
    public void startMvvmfx(@NotNull Stage primaryStage, @NotNull ConfigurableApplicationContext context) {
        Scene scene = new Scene(new StackPane());

        primaryStage.setScene(scene);
        primaryStage.setTitle("app.name");
        primaryStage.setResizable(true);
        primaryStage.setOnCloseRequest(event -> Platform.exit());

        Platform.runLater(() -> {
            primaryStage.show();
            primaryStage.requestFocus();
        });
    }

    @Override
    public void errorAction(@NotNull Throwable throwable) {
        // 重写此方法，自定义错误处理程序
    }

    @Override
    public @NotNull Scene splashScene() {
        // 重写次方法提供自定义SplashScreen
        return new Scene(new StackPane(new Text("123456")));
    }
}
```


## 从源码构建
OpenJfx Spring Boot Support 二进制包在JitPack.io上发布. 如果您想从源码构建，可以按照以下步骤操作：

- 克隆项目仓库到本地
- 使用Maven和Jdk21构建项目

## 开源许可证
本项目使用[Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0)
