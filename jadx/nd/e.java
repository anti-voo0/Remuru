package nd;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: DefaultFor.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.ANNOTATION_TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface e {
    String[] names() default {};

    String[] namesExceptions() default {};

    h0[] typeKinds() default {};

    Class<?>[] types() default {};

    i0[] value() default {};
}