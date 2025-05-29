module io.gitee.nn.openjfx.spring.support {
    requires org.slf4j;
    requires kotlin.stdlib;
    requires org.jetbrains.annotations;

    requires static javafx.controls;
    requires static de.saxsys.mvvmfx;

    requires static spring.beans;
    requires static spring.core;
    requires static spring.context;
    requires static spring.boot;
    requires static java.sql;

    opens io.gitee.n__n.openjfx.spring.support;
    exports io.gitee.n__n.openjfx.spring.support;
    exports io.gitee.n__n.openjfx.spring.support.annotation;
}