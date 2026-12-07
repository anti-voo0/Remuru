package xc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.a0;
import nd.p;
import nd.r;

/* JADX INFO: compiled from: EnsuresKeyForIf.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@nd.c(qualifier = f.class)
@p
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface c {

    /* JADX INFO: compiled from: EnsuresKeyForIf.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @nd.c(qualifier = f.class)
    @p
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        c[] value();
    }

    String[] expression();

    @a0("value")
    @r
    String[] map();

    boolean result();
}