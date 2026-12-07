package ad;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.q;

/* JADX INFO: compiled from: PartialRegex.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({})
@f0({e.class})
@q
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface a {
    String value() default "";
}