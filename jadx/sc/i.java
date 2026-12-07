package sc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: LTLengthOf.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@nd.f0({h.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface i {
    @nd.r
    String[] offset() default {};

    @nd.r
    String[] value();
}