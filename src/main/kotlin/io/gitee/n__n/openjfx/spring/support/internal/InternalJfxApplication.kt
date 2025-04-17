package io.gitee.n__n.openjfx.spring.support.internal

import javafx.application.Application
import javafx.application.Platform
import javafx.geometry.Pos
import javafx.scene.Scene
import javafx.scene.control.Alert
import javafx.scene.control.ButtonType
import javafx.scene.control.ProgressIndicator
import javafx.scene.layout.VBox
import javafx.scene.text.Text
import javafx.stage.Stage
import javafx.stage.StageStyle
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.context.ConfigurableApplicationContext
import org.springframework.context.annotation.AnnotationConfigApplicationContext
import java.io.File
import java.util.concurrent.CompletableFuture
import java.util.function.Consumer

/**
 * Abstract class for JFX application with Spring support.
 * <br>
 * Create by IDEA.
 * @author 李会祥
 * @date 2025/2/21
 */
abstract class InternalJfxApplication : Application() {
    companion object {
        val LOGGER: Logger = LoggerFactory.getLogger(InternalJfxApplication::class.java)
    }

    protected lateinit var context: ConfigurableApplicationContext

    private val splashIsShowing: CompletableFuture<Runnable> = CompletableFuture<Runnable>()

    protected open fun createContext(): ConfigurableApplicationContext {
        return AnnotationConfigApplicationContext(this.javaClass)
    }

    final override fun init() {
        CompletableFuture.supplyAsync {
            Thread.currentThread().contextClassLoader = this.javaClass.classLoader
            createContext()
        }.whenComplete { ctx, throwable ->
            if (throwable != null) {
                LOGGER.error("Failed to load spring application context: ", throwable)
                Platform.runLater { errorAction(throwable) }
            }
            context = ctx
            onInit(context)
        }.thenAcceptBoth(splashIsShowing) { ctx, closeSplash ->
            Platform.runLater(closeSplash)
        }
    }

    final override fun start(primaryStage: Stage) {
        val splashStage = Stage(StageStyle.TRANSPARENT)
        splashStage.scene = splashScene()
        splashStage.show()
        splashIsShowing.complete {
            splashStage.close()
            try {
                onStart(primaryStage, context)
            } catch (e: Exception) {
                Platform.runLater { errorAction(e) }
            }
        }
    }

    final override fun stop() {
        onStop()
        context.close()
    }

    open fun errorAction(throwable: Throwable) {
        val alert = Alert(
            Alert.AlertType.ERROR,
            "Oops! An unrecoverable error occurred.\n" + "Please contact your software vendor.\n\n" + "The application will stop now."
        )
        alert.showAndWait().ifPresent(Consumer { response: ButtonType? -> Platform.exit() })
    }

    open fun splashScene(): Scene {
        val property = System.getProperty("java.class.path")
        println("class path:$property")
        return Scene(VBox(Text(File(property).absolutePath), ProgressIndicator(-1.0)).also {
            it.alignment = Pos.CENTER
        }, 600.0, 400.0)
    }


    open fun onInit(context: ConfigurableApplicationContext) {
    }

    abstract fun onStart(primaryStage: Stage, context: ConfigurableApplicationContext)

    open fun onStop() {
    }
}