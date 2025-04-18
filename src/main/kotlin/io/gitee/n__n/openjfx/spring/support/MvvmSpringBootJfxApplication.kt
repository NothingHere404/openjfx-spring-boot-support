package io.gitee.n__n.openjfx.spring.support

import de.saxsys.mvvmfx.MvvmFX
import de.saxsys.mvvmfx.internal.MvvmfxApplication
import de.saxsys.mvvmfx.utils.notifications.NotificationCenter
import javafx.application.HostServices
import javafx.stage.Stage
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.context.annotation.Bean

/**
 * MvvmFX Spring Boot JFX Application.
 * <br></br>
 * Create by IDEA.
 * @author 李会祥
 * @date 2025/2/20
 */
abstract class MvvmSpringBootJfxApplication : SpringBootJfxApplication(), MvvmfxApplication {

    @Bean
    open fun hostServices(): HostServices {
        return this.hostServices
    }

    @Bean
    open fun notificationCenter(): NotificationCenter {
        return MvvmFX.getNotificationCenter()
    }

    final override fun onInit(context: ConfigurableApplicationContext) {
        MvvmFX.setCustomDependencyInjector { param -> context.getBean(param) }
        context.beanFactory.autowireBean(this)
        initMvvmfx(context)
    }

    final override fun onStart(primaryStage: Stage, context: ConfigurableApplicationContext) {
        startMvvmfx(primaryStage, context)
    }

    final override fun onStop() {
        stopMvvmfx()
    }

    final override fun initMvvmfx() {
    }

    final override fun startMvvmfx(primaryStage: Stage) {
    }

    open fun initMvvmfx(context: ConfigurableApplicationContext) {
    }

    abstract fun startMvvmfx(primaryStage: Stage, context: ConfigurableApplicationContext)

}
