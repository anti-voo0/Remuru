package sc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: SearchIndexFor.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@nd.f0({d0.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface c0 {
    @nd.r
    String[] value();
}