package tc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import nd.f0;
import nd.i0;

/* JADX INFO: compiled from: UnknownInitialization.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.TYPE_USE, ElementType.TYPE_PARAMETER})
@f0({})
@Documented
@Retention(RetentionPolicy.RUNTIME)
@nd.e({i0.LOCAL_VARIABLE, i0.RESOURCE_VARIABLE})
public @interface e {
    Class<?> value() default Object.class;
}