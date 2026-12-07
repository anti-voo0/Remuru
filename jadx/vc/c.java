package vc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.g0;
import nd.i0;

/* JADX INFO: compiled from: GuardSatisfied.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE})
@f0({f.class})
@g0({i0.RECEIVER, i0.PARAMETER, i0.RETURN})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface c {
    int value() default -1;
}