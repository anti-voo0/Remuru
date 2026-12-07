package androidx.camera.core.impl;

import androidx.annotation.c1;
import androidx.camera.core.impl.w0;
import androidx.camera.core.u1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ImageCaptureConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class q1 implements s3<androidx.camera.core.u1>, u1, androidx.camera.core.internal.h {
    public static final w0.a<Integer> N;
    public static final w0.a<Integer> O;
    public static final w0.a<t0> P;
    public static final w0.a<Integer> Q;
    public static final w0.a<Integer> R;
    public static final w0.a<Integer> S;
    public static final w0.a<androidx.camera.core.f2> T;
    public static final w0.a<Boolean> U;
    public static final w0.a<Integer> V;
    public static final w0.a<Integer> W;
    public static final w0.a<u1.o> X;
    public static final w0.a<androidx.camera.core.resolutionselector.c> Y;
    public static final w0.a<Boolean> Z;
    private final m2 M;

    static {
        Class cls = Integer.TYPE;
        N = w0.a.a("camerax.core.imageCapture.captureMode", cls);
        O = w0.a.a("camerax.core.imageCapture.flashMode", cls);
        P = w0.a.a("camerax.core.imageCapture.captureBundle", t0.class);
        Q = w0.a.a("camerax.core.imageCapture.bufferFormat", Integer.class);
        R = w0.a.a("camerax.core.imageCapture.outputFormat", Integer.class);
        S = w0.a.a("camerax.core.imageCapture.maxCaptureStages", Integer.class);
        T = w0.a.a("camerax.core.imageCapture.imageReaderProxyProvider", androidx.camera.core.f2.class);
        U = w0.a.a("camerax.core.imageCapture.useSoftwareJpegEncoder", Boolean.TYPE);
        V = w0.a.a("camerax.core.imageCapture.flashType", cls);
        W = w0.a.a("camerax.core.imageCapture.jpegCompressionQuality", cls);
        X = w0.a.a("camerax.core.imageCapture.screenFlash", u1.o.class);
        Y = w0.a.a("camerax.core.useCase.postviewResolutionSelector", androidx.camera.core.resolutionselector.c.class);
        Z = w0.a.a("camerax.core.useCase.isPostviewEnabled", Boolean.class);
    }

    public q1(@androidx.annotation.o0 m2 m2Var) {
        this.M = m2Var;
    }

    @androidx.annotation.g0(from = 1, to = 100)
    public int A0(@androidx.annotation.g0(from = 1, to = 100) int i10) {
        return ((Integer) f(W, Integer.valueOf(i10))).intValue();
    }

    public int B0() {
        return ((Integer) c(S)).intValue();
    }

    public int C0(int i10) {
        return ((Integer) f(S, Integer.valueOf(i10))).intValue();
    }

    @androidx.annotation.q0
    public androidx.camera.core.resolutionselector.c D0() {
        return (androidx.camera.core.resolutionselector.c) f(Y, null);
    }

    @Override // androidx.camera.core.internal.h
    @androidx.annotation.q0
    public Executor E(@androidx.annotation.q0 Executor executor) {
        return (Executor) f(androidx.camera.core.internal.h.I, executor);
    }

    @androidx.annotation.q0
    public u1.o E0() {
        return (u1.o) f(X, null);
    }

    public boolean F0() {
        return g(N);
    }

    public boolean G0() {
        return ((Boolean) f(Z, Boolean.FALSE)).booleanValue();
    }

    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public boolean H0() {
        return ((Boolean) f(U, Boolean.FALSE)).booleanValue();
    }

    @Override // androidx.camera.core.internal.h
    @androidx.annotation.o0
    public Executor J() {
        return (Executor) c(androidx.camera.core.internal.h.I);
    }

    @Override // androidx.camera.core.impl.u2
    @androidx.annotation.o0
    public w0 getConfig() {
        return this.M;
    }

    @Override // androidx.camera.core.impl.t1
    public int getInputFormat() {
        return ((Integer) c(t1.f4661j)).intValue();
    }

    @androidx.annotation.o0
    public Integer p0() {
        return (Integer) c(Q);
    }

    @androidx.annotation.q0
    public Integer q0(@androidx.annotation.q0 Integer num) {
        return (Integer) f(Q, num);
    }

    @androidx.annotation.o0
    public t0 r0() {
        return (t0) c(P);
    }

    @androidx.annotation.q0
    public t0 s0(@androidx.annotation.q0 t0 t0Var) {
        return (t0) f(P, t0Var);
    }

    public int t0() {
        return ((Integer) c(N)).intValue();
    }

    public int u0() {
        return ((Integer) c(O)).intValue();
    }

    public int v0(int i10) {
        return ((Integer) f(O, Integer.valueOf(i10))).intValue();
    }

    public int w0() {
        return ((Integer) c(V)).intValue();
    }

    public int x0(int i10) {
        return ((Integer) f(V, Integer.valueOf(i10))).intValue();
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.f2 y0() {
        return (androidx.camera.core.f2) f(T, null);
    }

    @androidx.annotation.g0(from = 1, to = 100)
    public int z0() {
        return ((Integer) c(W)).intValue();
    }
}