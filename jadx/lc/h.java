package lc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.a0;
import nd.y;

/* JADX INFO: compiled from: RequiresCalledMethods.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@y(qualifier = lc.a.class)
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface h {

    /* JADX INFO: compiled from: RequiresCalledMethods.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @y(qualifier = lc.a.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        h[] value();
    }

    @a0("value")
    String[] methods();

    String[] value();
}