package yc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.p;
import nd.x;

/* JADX INFO: compiled from: EnsuresPresent.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@p
@x(qualifier = i.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface a {
    String[] value();
}