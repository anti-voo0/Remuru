package org.intellij.lang.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Flow.java */
/* JADX INFO: loaded from: classes7.dex */
@Target({ElementType.PARAMETER, ElementType.METHOD})
@Retention(RetentionPolicy.CLASS)
public @interface a {

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f116534p0 = "The return value of this method";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String f116533o0 = "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final String f116532n0 = "this";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f116531m0 = "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final String f116535q0 = "this";

    String source() default "The method argument (if parameter was annotated) or this container (if instance method was annotated)";

    boolean sourceIsContainer() default false;

    String target() default "This container (if the parameter was annotated) or the return value (if instance method was annotated)";

    boolean targetIsContainer() default false;
}