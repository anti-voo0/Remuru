package xc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.r;

/* JADX INFO: compiled from: KeyFor.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@f0({n.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface f {
    @r
    String[] value();
}