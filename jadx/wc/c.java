package wc;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.i0;

/* JADX INFO: compiled from: MustCall.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@f0({e.class})
@nd.h
@Retention(RetentionPolicy.RUNTIME)
@nd.e({i0.EXCEPTION_PARAMETER, i0.UPPER_BOUND})
public @interface c {
    String[] value() default {};
}