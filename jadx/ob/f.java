package ob;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: LazyClassKey.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.FIELD, ElementType.TYPE})
@dagger.f
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface f {
    Class<?> value();
}