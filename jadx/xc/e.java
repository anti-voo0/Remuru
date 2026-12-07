package xc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.p;

/* JADX INFO: compiled from: EnsuresNonNullIf.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@nd.c(qualifier = i.class)
@p
@Documented
@Repeatable(a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface e {

    /* JADX INFO: compiled from: EnsuresNonNullIf.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @nd.c(qualifier = i.class)
    @p
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface a {
        e[] value();
    }

    String[] expression();

    boolean result();
}