package pb;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: SchedulerSupport.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.CONSTRUCTOR, ElementType.METHOD, ElementType.TYPE})
@Documented
@Retention(RetentionPolicy.RUNTIME)
public @interface h {

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final String f118155x0 = "io.reactivex:single";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final String f118154w0 = "io.reactivex:trampoline";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final String f118153v0 = "io.reactivex:new-thread";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f118152u0 = "io.reactivex:io";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f118151t0 = "io.reactivex:computation";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f118150s0 = "custom";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final String f118149r0 = "none";

    String value();
}