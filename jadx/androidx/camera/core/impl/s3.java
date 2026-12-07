package androidx.camera.core.impl;

import android.util.Range;
import androidx.camera.core.impl.t3;
import androidx.camera.core.impl.u0;
import androidx.camera.core.impl.w0;
import androidx.camera.core.impl.z2;
import androidx.camera.core.internal.m;
import androidx.camera.core.t3;

/* JADX INFO: compiled from: UseCaseConfig.java */
/* JADX INFO: loaded from: classes.dex */
public interface s3<T extends androidx.camera.core.t3> extends androidx.camera.core.internal.m<T>, t1 {
    public static final w0.a<Integer> B;
    public static final w0.a<Range<Integer>> C;
    public static final w0.a<Boolean> D;
    public static final w0.a<Boolean> E;
    public static final w0.a<t3.b> F;
    public static final w0.a<Integer> G;
    public static final w0.a<Integer> H;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final w0.a<z2> f4657x = w0.a.a("camerax.core.useCase.defaultSessionConfig", z2.class);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final w0.a<u0> f4658y = w0.a.a("camerax.core.useCase.defaultCaptureConfig", u0.class);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final w0.a<z2.e> f4659z = w0.a.a("camerax.core.useCase.sessionConfigUnpacker", z2.e.class);
    public static final w0.a<u0.b> A = w0.a.a("camerax.core.useCase.captureConfigUnpacker", u0.b.class);

    /* JADX INFO: compiled from: UseCaseConfig.java */
    public interface a<T extends androidx.camera.core.t3, C extends s3<T>, B> extends m.a<T, B>, androidx.camera.core.w0<T> {
        @androidx.annotation.o0
        B a(boolean z10);

        @androidx.annotation.o0
        B d(boolean z10);

        @androidx.annotation.o0
        B e(@androidx.annotation.o0 z2 z2Var);

        @androidx.annotation.o0
        B g(@androidx.annotation.o0 t3.b bVar);

        @androidx.annotation.o0
        B h(@androidx.annotation.o0 u0 u0Var);

        @androidx.annotation.o0
        B i(int i10);

        @androidx.annotation.o0
        B k(@androidx.annotation.o0 u0.b bVar);

        @androidx.annotation.o0
        C u();

        @androidx.annotation.o0
        B v(@androidx.annotation.o0 z2.e eVar);
    }

    static {
        Class cls = Integer.TYPE;
        B = w0.a.a("camerax.core.useCase.surfaceOccupancyPriority", cls);
        C = w0.a.a("camerax.core.useCase.targetFrameRate", Range.class);
        Class cls2 = Boolean.TYPE;
        D = w0.a.a("camerax.core.useCase.zslDisabled", cls2);
        E = w0.a.a("camerax.core.useCase.highResolutionDisabled", cls2);
        F = w0.a.a("camerax.core.useCase.captureType", t3.b.class);
        G = w0.a.a("camerax.core.useCase.previewStabilizationMode", cls);
        H = w0.a.a("camerax.core.useCase.videoStabilizationMode", cls);
    }

    @androidx.annotation.o0
    default z2 F() {
        return (z2) c(f4657x);
    }

    default boolean M(boolean z10) {
        return ((Boolean) f(E, Boolean.valueOf(z10))).booleanValue();
    }

    @androidx.annotation.o0
    default Range<Integer> T() {
        return (Range) c(C);
    }

    @androidx.annotation.q0
    default u0 V(@androidx.annotation.q0 u0 u0Var) {
        return (u0) f(f4658y, u0Var);
    }

    @androidx.annotation.q0
    default Range<Integer> b0(@androidx.annotation.q0 Range<Integer> range) {
        return (Range) f(C, range);
    }

    @androidx.annotation.o0
    default u0.b g0() {
        return (u0.b) c(A);
    }

    default boolean i0(boolean z10) {
        return ((Boolean) f(D, Boolean.valueOf(z10))).booleanValue();
    }

    default int j0() {
        return ((Integer) c(B)).intValue();
    }

    @androidx.annotation.o0
    default z2.e k0() {
        return (z2.e) c(f4659z);
    }

    @androidx.annotation.o0
    default t3.b l0() {
        return (t3.b) c(F);
    }

    @androidx.annotation.q0
    default z2 n(@androidx.annotation.q0 z2 z2Var) {
        return (z2) f(f4657x, z2Var);
    }

    @androidx.annotation.o0
    default u0 n0() {
        return (u0) c(f4658y);
    }

    @androidx.annotation.q0
    default z2.e o0(@androidx.annotation.q0 z2.e eVar) {
        return (z2.e) f(f4659z, eVar);
    }

    @androidx.annotation.q0
    default u0.b p(@androidx.annotation.q0 u0.b bVar) {
        return (u0.b) f(A, bVar);
    }

    default int v() {
        return ((Integer) f(H, 0)).intValue();
    }

    default int w(int i10) {
        return ((Integer) f(B, Integer.valueOf(i10))).intValue();
    }

    default int x() {
        return ((Integer) f(G, 0)).intValue();
    }
}