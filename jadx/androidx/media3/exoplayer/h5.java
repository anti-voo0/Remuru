package androidx.media3.exoplayer;

import androidx.media3.exoplayer.e5;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: compiled from: Renderer.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public interface h5 extends e5.b {
    public static final int A0 = 22;
    public static final int B0 = 23;
    public static final int C0 = 10000;
    public static final int D0 = 0;
    public static final int E0 = 1;
    public static final int F0 = 2;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final long f52025c0 = 10000;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final long f52026d0 = 1000000;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f52027e0 = 1;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f52028f0 = 2;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f52029g0 = 3;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f52030h0 = 4;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f52031i0 = 5;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f52032j0 = 6;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f52033k0 = 7;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int f52034l0 = 8;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int f52035m0 = 9;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f52036n0 = 10;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f52037o0 = 11;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f52038q0 = 12;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int f52039r0 = 13;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int f52040s0 = 14;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int f52041t0 = 15;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int f52042u0 = 16;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f52043v0 = 17;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f52044w0 = 18;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final int f52045x0 = 19;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f52046y0 = 20;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int f52047z0 = 21;

    /* JADX INFO: compiled from: Renderer.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: compiled from: Renderer.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: Renderer.java */
    public interface c {
        void a();

        void b();
    }

    void E(int i10, androidx.media3.exoplayer.analytics.j4 j4Var, androidx.media3.common.util.k kVar);

    default void F() {
    }

    void G();

    void K() throws IOException;

    default boolean L(long j10) {
        return false;
    }

    default long N(long j10, long j11) {
        if (getState() == 1) {
            return (isReady() || b()) ? 1000000L : 10000L;
        }
        return 10000L;
    }

    void O(androidx.media3.common.o4 o4Var);

    i5 P();

    default void R(float f10, float f11) throws ExoPlaybackException {
    }

    boolean b();

    void e();

    void f(long j10, long j11) throws ExoPlaybackException;

    @androidx.annotation.q0
    androidx.media3.exoplayer.source.q1 g();

    String getName();

    int getState();

    int h();

    boolean i();

    boolean isReady();

    void k(k5 k5Var, androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, boolean z10, boolean z11, long j11, long j12, s0.b bVar) throws ExoPlaybackException;

    void p(androidx.media3.common.m0[] m0VarArr, androidx.media3.exoplayer.source.q1 q1Var, long j10, long j11, s0.b bVar) throws ExoPlaybackException;

    default void release() {
    }

    void reset();

    boolean s();

    void start() throws ExoPlaybackException;

    void stop();

    void v(long j10, boolean z10) throws ExoPlaybackException;

    long y();

    @androidx.annotation.q0
    x3 z();
}