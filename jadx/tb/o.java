package tb;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: Syntax.java */
/* JADX INFO: loaded from: classes7.dex */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@vb.c(applicableTo = CharSequence.class)
public @interface o {
    String value();

    vb.g when() default vb.g.ALWAYS;
}