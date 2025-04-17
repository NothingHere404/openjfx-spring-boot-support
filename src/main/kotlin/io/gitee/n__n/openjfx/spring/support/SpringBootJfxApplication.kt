package io.gitee.n__n.openjfx.spring.support

import io.gitee.n__n.openjfx.spring.support.internal.InternalJfxApplication
import org.springframework.boot.SpringApplication
import org.springframework.context.ConfigurableApplicationContext

/**
 * Spring Boot JFX Application.
 * <br></br>
 * Create by IDEA.
 * @author 李会祥
 * @date 2025/2/20
 */
abstract class SpringBootJfxApplication : InternalJfxApplication() {
    final override fun createContext(): ConfigurableApplicationContext {
        return SpringApplication.run(this.javaClass, *parameters.raw.toTypedArray())
    }
}