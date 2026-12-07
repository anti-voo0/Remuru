package ud;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: NeedsPermission.java */
/* JADX INFO: loaded from: classes8.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface b {
    int maxSdkVersion() default 0;

    String[] value();
}