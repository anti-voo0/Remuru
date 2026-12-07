package ld;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.a0;

/* JADX INFO: compiled from: EnsuresMinLenIf.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@nd.c(qualifier = o.class)
@nd.p
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface g {

    /* JADX INFO: compiled from: EnsuresMinLenIf.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @nd.c(qualifier = o.class)
    @nd.p
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        g[] value();
    }

    String[] expression();

    boolean result();

    @a0("value")
    int targetValue() default 0;
}