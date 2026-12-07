package androidx.camera.core.impl;

import androidx.camera.core.impl.w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: compiled from: CameraConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface x extends u2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w0.a<t3> f4929a = w0.a.a("camerax.core.camera.useCaseConfigFactory", t3.class);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w0.a<o1> f4930b = w0.a.a("camerax.core.camera.compatibilityId", o1.class);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w0.a<Integer> f4931c = w0.a.a("camerax.core.camera.useCaseCombinationRequiredRule", Integer.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w0.a<b3> f4932d = w0.a.a("camerax.core.camera.SessionProcessor", b3.class);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final w0.a<Boolean> f4933e = w0.a.a("camerax.core.camera.isZslDisabled", Boolean.class);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final w0.a<Boolean> f4934f = w0.a.a("camerax.core.camera.isPostviewSupported", Boolean.class);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w0.a<Boolean> f4935g = w0.a.a("camerax.core.camera.isCaptureProcessProgressSupported", Boolean.class);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f4936h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f4937i = 1;

    /* JADX INFO: compiled from: CameraConfig.java */
    public interface a<B> {
        @androidx.annotation.o0
        B a(boolean z10);

        @androidx.annotation.o0
        B b(@androidx.annotation.o0 o1 o1Var);

        @androidx.annotation.o0
        B c(@androidx.annotation.o0 b3 b3Var);

        @androidx.annotation.o0
        B d(int i10);

        B e(boolean z10);

        @androidx.annotation.o0
        B f(@androidx.annotation.o0 t3 t3Var);

        B g(boolean z10);
    }

    /* JADX INFO: compiled from: CameraConfig.java */
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @androidx.annotation.o0
    o1 L();

    @androidx.annotation.q0
    default b3 P(@androidx.annotation.q0 b3 b3Var) {
        return (b3) f(f4932d, b3Var);
    }

    default int X() {
        return ((Integer) f(f4931c, 0)).intValue();
    }

    @androidx.annotation.o0
    default b3 Z() {
        return (b3) c(f4932d);
    }

    default boolean a() {
        return ((Boolean) f(f4934f, Boolean.FALSE)).booleanValue();
    }

    default boolean b() {
        return ((Boolean) f(f4935g, Boolean.FALSE)).booleanValue();
    }

    @androidx.annotation.o0
    default t3 l() {
        return (t3) f(f4929a, t3.f4664a);
    }
}