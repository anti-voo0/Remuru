package hd;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;

/* JADX INFO: compiled from: MethodVal.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@f0({m.class})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface i {
    String[] className();

    String[] methodName();

    int[] params();
}