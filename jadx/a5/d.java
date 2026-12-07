package a5;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: GlideOption.java */
/* JADX INFO: loaded from: classes3.dex */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f45a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f46b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f47c = 2;

    boolean memoizeStaticMethod() default false;

    int override() default 0;

    boolean skipStaticMethod() default false;

    String staticMethodName() default "";
}