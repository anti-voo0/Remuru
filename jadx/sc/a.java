package sc;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: EnsuresLTLengthOf.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
@nd.p
@nd.x(qualifier = i.class)
@Documented
@Repeatable(InterfaceC1314a.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface a {

    /* JADX INFO: renamed from: sc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EnsuresLTLengthOf.java */
    @Target({ElementType.METHOD, ElementType.CONSTRUCTOR})
    @nd.p
    @nd.x(qualifier = i.class)
    @Documented
    @Retention(RetentionPolicy.RUNTIME)
    public @interface InterfaceC1314a {
        a[] value();
    }

    @nd.a0("offset")
    @nd.r
    String[] offset() default {};

    @nd.a0("value")
    @nd.r
    String[] targetValue();

    @nd.r
    String[] value();
}