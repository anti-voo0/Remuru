package androidx.camera.core.impl;

import androidx.annotation.c1;
import androidx.camera.core.h1;
import androidx.camera.core.impl.w0;

/* JADX INFO: compiled from: ImageAnalysisConfig.java */
/* JADX INFO: loaded from: classes.dex */
public final class p1 implements s3<androidx.camera.core.h1>, u1, androidx.camera.core.internal.n {
    public static final w0.a<Integer> N = w0.a.a("camerax.core.imageAnalysis.backpressureStrategy", h1.b.class);
    public static final w0.a<Integer> O = w0.a.a("camerax.core.imageAnalysis.imageQueueDepth", Integer.TYPE);
    public static final w0.a<androidx.camera.core.f2> P = w0.a.a("camerax.core.imageAnalysis.imageReaderProxyProvider", androidx.camera.core.f2.class);
    public static final w0.a<Integer> Q = w0.a.a("camerax.core.imageAnalysis.outputImageFormat", h1.e.class);
    public static final w0.a<Boolean> R = w0.a.a("camerax.core.imageAnalysis.onePixelShiftEnabled", Boolean.class);
    public static final w0.a<Boolean> S = w0.a.a("camerax.core.imageAnalysis.outputImageRotationEnabled", Boolean.class);
    private final m2 M;

    public p1(@androidx.annotation.o0 m2 m2Var) {
        this.M = m2Var;
    }

    @Override // androidx.camera.core.impl.u2
    @androidx.annotation.o0
    public w0 getConfig() {
        return this.M;
    }

    @Override // androidx.camera.core.impl.t1
    public int getInputFormat() {
        return 35;
    }

    public int p0() {
        return ((Integer) c(N)).intValue();
    }

    public int q0(int i10) {
        return ((Integer) f(N, Integer.valueOf(i10))).intValue();
    }

    public int r0() {
        return ((Integer) c(O)).intValue();
    }

    public int s0(int i10) {
        return ((Integer) f(O, Integer.valueOf(i10))).intValue();
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public androidx.camera.core.f2 t0() {
        return (androidx.camera.core.f2) f(P, null);
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Boolean u0(@androidx.annotation.q0 Boolean bool) {
        return (Boolean) f(R, bool);
    }

    public int v0(int i10) {
        return ((Integer) f(Q, Integer.valueOf(i10))).intValue();
    }

    @androidx.annotation.q0
    @androidx.annotation.c1({c1.a.LIBRARY_GROUP})
    public Boolean w0(@androidx.annotation.q0 Boolean bool) {
        return (Boolean) f(S, bool);
    }
}