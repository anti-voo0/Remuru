package wc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.p;
import nd.r;

/* JADX INFO: compiled from: CreatesMustCallFor.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD})
@p
@Repeatable(InterfaceC1336a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface a {

    /* JADX INFO: renamed from: wc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CreatesMustCallFor.java */
    @Target({ElementType.METHOD})
    @p
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC1336a {
        a[] value();
    }

    @r
    String value() default "this";
}