package androidx.media3.exoplayer;

import android.annotation.SuppressLint;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: RendererCapabilities.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface i5 {
    public static final int G0 = 7;
    public static final int H0 = 24;
    public static final int I0 = 16;
    public static final int J0 = 8;
    public static final int K0 = 0;
    public static final int L0 = 32;
    public static final int M0 = 32;
    public static final int N0 = 0;
    public static final int O0 = 64;
    public static final int P0 = 64;
    public static final int Q0 = 0;
    public static final int R0 = 384;
    public static final int S0 = 256;
    public static final int T0 = 128;
    public static final int U0 = 0;
    public static final int V0 = 3584;
    public static final int W0 = 2048;
    public static final int X0 = 1024;
    public static final int Y0 = 512;
    public static final int Z0 = 0;

    /* JADX INFO: compiled from: RendererCapabilities.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: RendererCapabilities.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: RendererCapabilities.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: RendererCapabilities.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: RendererCapabilities.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: RendererCapabilities.java */
    public interface f {
        void a(h5 h5Var);
    }

    /* JADX INFO: compiled from: RendererCapabilities.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface g {
    }

    @SuppressLint({"WrongConstant"})
    static int A(int i10) {
        return i10 & 7;
    }

    @SuppressLint({"WrongConstant"})
    static int C(int i10) {
        return i10 & R0;
    }

    static boolean D(int i10, boolean z10) {
        int i11 = i10 & 7;
        if (i11 != 4) {
            return z10 && i11 == 3;
        }
        return true;
    }

    static int H(int i10, int i11, int i12, int i13, int i14) {
        return t(i10, i11, i12, i13, i14, 0);
    }

    @SuppressLint({"WrongConstant"})
    static int I(int i10) {
        return i10 & 32;
    }

    static int J(int i10) {
        return l(i10, 0, 0, 0);
    }

    static int l(int i10, int i11, int i12, int i13) {
        return t(i10, i11, i12, 0, 128, i13);
    }

    @SuppressLint({"WrongConstant"})
    static int m(int i10) {
        return i10 & 24;
    }

    @SuppressLint({"WrongConstant"})
    static int q(int i10) {
        return i10 & V0;
    }

    @SuppressLint({"WrongConstant"})
    static int t(int i10, int i11, int i12, int i13, int i14, int i15) {
        return i10 | i11 | i12 | i13 | i14 | i15;
    }

    @SuppressLint({"WrongConstant"})
    static int u(int i10) {
        return i10 & 64;
    }

    static int w(int i10, int i11, int i12) {
        return t(i10, i11, i12, 0, 128, 0);
    }

    default void B() {
    }

    default void Q(f fVar) {
    }

    int S() throws ExoPlaybackException;

    int a(androidx.media3.common.m0 m0Var) throws ExoPlaybackException;

    String getName();

    int h();
}