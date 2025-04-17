module io.gitee.nn.openjfx.spring.support {
    requires static javafx.controls;
    requires static de.saxsys.mvvmfx;
    requires static org.slf4j;

    requires static kotlin.stdlib;
    requires static spring.beans;
    requires static spring.core;
    requires static spring.context;
    requires static spring.boot;
    requires static java.sql;
    requires static annotations;

    opens io.gitee.n__n.openjfx.spring.support;
    exports io.gitee.n__n.openjfx.spring.support;
    exports io.gitee.n__n.openjfx.spring.support.annotation;
}