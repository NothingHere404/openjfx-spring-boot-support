package io.gitee.n__n.openjfx.spring.support

import io.gitee.n__n.openjfx.spring.support.internal.InternalJfxApplication
import org.springframework.context.ConfigurableApplicationContext

/**
 * Spring JFX Application.
 * <br></br>
 * Create by IDEA.
 * @author 李会祥
 * @date 2025/2/20
 */
abstract class SpringJfxApplication : InternalJfxApplication() {
    final override fun createContext(): ConfigurableApplicationContext {
        return super.createContext()
    }
}