package vc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.y;

/* JADX INFO: compiled from: Holding.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@y(qualifier = h.class)
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface g {
    String[] value();
}