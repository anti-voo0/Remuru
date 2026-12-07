package vc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.p;

/* JADX INFO: compiled from: EnsuresLockHeldIf.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@nd.c(qualifier = h.class)
@p
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface b {

    /* JADX INFO: compiled from: EnsuresLockHeldIf.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @nd.c(qualifier = h.class)
    @p
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        b[] value();
    }

    String[] expression();

    boolean result();
}