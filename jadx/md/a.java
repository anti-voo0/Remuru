package md;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: AssertMethod.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface a {
    boolean isAssertFalse() default false;

    int parameter() default 1;

    Class<?> value() default AssertionError.class;
}