package io.gitee.n__n.openjfx.spring.support.annotation

import org.springframework.core.annotation.AliasFor
import org.springframework.stereotype.Component

/**
 * Indicates that an annotated class is a controller for a JavaFX FXML file.
 * <br>
 * Create by IDEA.
 * @author 李会祥
 * @date 2025/2/21
 */
@Target(AnnotationTarget.TYPE)
@Retention(AnnotationRetention.RUNTIME)
@MustBeDocumented
@Component
annotation class UIFxmlView(
    /**
     * Alias for [Component.value].
     */
    @get:AliasFor(annotation = Component::class)
    val value: String = ""
)
