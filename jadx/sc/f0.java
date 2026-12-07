package sc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: SubstringIndexFor.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@nd.f0({g0.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface f0 {
    @nd.r
    String[] offset();

    @nd.r
    String[] value();
}