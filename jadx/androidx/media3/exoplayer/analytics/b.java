package androidx.media3.exoplayer.analytics;

import android.util.SparseArray;
import androidx.media3.common.PlaybackException;
import androidx.media3.common.b5;
import androidx.media3.common.m1;
import androidx.media3.common.o4;
import androidx.media3.common.t4;
import androidx.media3.common.x4;
import androidx.media3.exoplayer.audio.AudioSink;
import androidx.media3.exoplayer.source.s0;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: AnalyticsListener.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {

    @androidx.media3.common.util.h1
    public static final int A = 26;

    @androidx.media3.common.util.h1
    public static final int B = 28;

    @androidx.media3.common.util.h1
    public static final int C = 27;

    @androidx.media3.common.util.h1
    public static final int D = 29;

    @androidx.media3.common.util.h1
    public static final int E = 30;

    @androidx.media3.common.util.h1
    public static final int F = 1000;

    @androidx.media3.common.util.h1
    public static final int G = 1001;

    @androidx.media3.common.util.h1
    public static final int H = 1002;

    @androidx.media3.common.util.h1
    public static final int I = 1003;

    @androidx.media3.common.util.h1
    public static final int J = 1004;

    @androidx.media3.common.util.h1
    public static final int K = 1005;

    @androidx.media3.common.util.h1
    public static final int L = 1006;

    @androidx.media3.common.util.h1
    public static final int M = 1007;

    @androidx.media3.common.util.h1
    public static final int N = 1008;

    @androidx.media3.common.util.h1
    public static final int O = 1009;

    @androidx.media3.common.util.h1
    public static final int P = 1010;

    @androidx.media3.common.util.h1
    public static final int Q = 1011;

    @androidx.media3.common.util.h1
    public static final int R = 1012;

    @androidx.media3.common.util.h1
    public static final int S = 1013;

    @androidx.media3.common.util.h1
    public static final int T = 1014;

    @androidx.media3.common.util.h1
    public static final int U = 1015;

    @androidx.media3.common.util.h1
    public static final int V = 1016;

    @androidx.media3.common.util.h1
    public static final int W = 1017;

    @androidx.media3.common.util.h1
    public static final int X = 1018;

    @androidx.media3.common.util.h1
    public static final int Y = 1019;

    @androidx.media3.common.util.h1
    public static final int Z = 1020;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50368a = 0;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50369a0 = 1021;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50370b = 1;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50371b0 = 1022;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50372c = 2;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50373c0 = 1023;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50374d = 3;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50375d0 = 1024;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50376e = 4;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50377e0 = 1025;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50378f = 5;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50379f0 = 1026;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50380g = 6;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50381g0 = 1027;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50382h = 7;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50383h0 = 1028;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50384i = 8;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50385i0 = 1029;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50386j = 9;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50387j0 = 1030;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50388k = 10;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50389k0 = 1031;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50390l = 11;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50391l0 = 1032;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50392m = 12;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50393m0 = 1033;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50394n = 13;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50395n0 = 1034;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50396o = 14;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50397p = 15;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50398q = 16;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50399r = 17;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50400s = 18;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50401t = 19;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50402u = 20;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50403v = 21;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50404w = 22;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50405x = 23;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50406y = 24;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.media3.common.util.h1
    public static final int f50407z = 25;

    /* JADX INFO: compiled from: AnalyticsListener.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @androidx.media3.common.util.h1
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface a {
    }

    /* JADX INFO: renamed from: androidx.media3.exoplayer.analytics.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsListener.java */
    @androidx.media3.common.util.h1
    public static final class C0437b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f50408a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final o4 f50409b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f50410c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        public final s0.b f50411d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f50412e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final o4 f50413f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f50414g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        public final s0.b f50415h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final long f50416i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final long f50417j;

        public C0437b(long j10, o4 o4Var, int i10, @androidx.annotation.q0 s0.b bVar, long j11, o4 o4Var2, int i11, @androidx.annotation.q0 s0.b bVar2, long j12, long j13) {
            this.f50408a = j10;
            this.f50409b = o4Var;
            this.f50410c = i10;
            this.f50411d = bVar;
            this.f50412e = j11;
            this.f50413f = o4Var2;
            this.f50414g = i11;
            this.f50415h = bVar2;
            this.f50416i = j12;
            this.f50417j = j13;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && C0437b.class == obj.getClass()) {
                C0437b c0437b = (C0437b) obj;
                if (this.f50408a == c0437b.f50408a && this.f50410c == c0437b.f50410c && this.f50412e == c0437b.f50412e && this.f50414g == c0437b.f50414g && this.f50416i == c0437b.f50416i && this.f50417j == c0437b.f50417j && Objects.equals(this.f50409b, c0437b.f50409b) && Objects.equals(this.f50411d, c0437b.f50411d) && Objects.equals(this.f50413f, c0437b.f50413f) && Objects.equals(this.f50415h, c0437b.f50415h)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(Long.valueOf(this.f50408a), this.f50409b, Integer.valueOf(this.f50410c), this.f50411d, Long.valueOf(this.f50412e), this.f50413f, Integer.valueOf(this.f50414g), this.f50415h, Long.valueOf(this.f50416i), Long.valueOf(this.f50417j));
        }
    }

    /* JADX INFO: compiled from: AnalyticsListener.java */
    @androidx.media3.common.util.h1
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final androidx.media3.common.i0 f50418a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final SparseArray<C0437b> f50419b;

        public c(androidx.media3.common.i0 i0Var, SparseArray<C0437b> sparseArray) {
            this.f50418a = i0Var;
            SparseArray<C0437b> sparseArray2 = new SparseArray<>(i0Var.e());
            for (int i10 = 0; i10 < i0Var.e(); i10++) {
                int iD = i0Var.d(i10);
                C0437b c0437b = sparseArray.get(iD);
                c0437b.getClass();
                sparseArray2.append(iD, c0437b);
            }
            this.f50419b = sparseArray2;
        }

        public boolean a(int i10) {
            return this.f50418a.a(i10);
        }

        public boolean b(int... iArr) {
            return this.f50418a.c(iArr);
        }

        public int c(int i10) {
            return this.f50418a.d(i10);
        }

        public C0437b d(int i10) {
            C0437b c0437b = this.f50419b.get(i10);
            c0437b.getClass();
            return c0437b;
        }

        public int e() {
            return this.f50418a.e();
        }
    }

    @androidx.media3.common.util.h1
    default void A(C0437b c0437b, androidx.media3.exoplayer.source.g0 g0Var) {
    }

    @androidx.media3.common.util.h1
    default void A0(C0437b c0437b, androidx.media3.common.f1 f1Var) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void B(C0437b c0437b, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void C(C0437b c0437b, int i10, long j10) {
    }

    @androidx.media3.common.util.h1
    default void C0(C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void D(C0437b c0437b, String str, long j10) {
    }

    @androidx.media3.common.util.h1
    default void E(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void E0(C0437b c0437b, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar) {
    }

    @androidx.media3.common.util.h1
    default void F(C0437b c0437b, x4 x4Var) {
    }

    @androidx.media3.common.util.h1
    default void H(C0437b c0437b, b5 b5Var) {
    }

    @androidx.media3.common.util.h1
    default void I(C0437b c0437b, long j10) {
    }

    @androidx.media3.common.util.h1
    default void J(C0437b c0437b, long j10, int i10) {
    }

    @androidx.media3.common.util.h1
    default void K(C0437b c0437b, androidx.media3.exoplayer.source.g0 g0Var) {
    }

    @androidx.media3.common.util.h1
    default void L(androidx.media3.common.m1 m1Var, c cVar) {
    }

    @androidx.media3.common.util.h1
    default void M(C0437b c0437b, androidx.media3.common.e0 e0Var) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void N(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void O(C0437b c0437b, Object obj, long j10) {
    }

    @androidx.media3.common.util.h1
    default void P(C0437b c0437b, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void Q(C0437b c0437b, int i10, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void R(C0437b c0437b, androidx.media3.common.g1 g1Var) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void S(C0437b c0437b, List<androidx.media3.common.text.a> list) {
    }

    @androidx.media3.common.util.h1
    default void T(C0437b c0437b, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void U(C0437b c0437b, PlaybackException playbackException) {
    }

    @androidx.media3.common.util.h1
    default void V(C0437b c0437b, long j10) {
    }

    @androidx.media3.common.util.h1
    default void W(C0437b c0437b, androidx.media3.exoplayer.e eVar) {
    }

    @androidx.media3.common.util.h1
    default void X(C0437b c0437b, androidx.media3.common.f1 f1Var) {
    }

    @androidx.media3.common.util.h1
    default void Y(C0437b c0437b, androidx.media3.exoplayer.drm.n0 n0Var) {
    }

    @androidx.media3.common.util.h1
    default void Z(C0437b c0437b, androidx.media3.common.h hVar) {
    }

    @androidx.media3.common.util.h1
    default void a0(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    default void b(C0437b c0437b, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void b0(C0437b c0437b, androidx.media3.exoplayer.e eVar) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void c(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    default void c0(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void d(C0437b c0437b, boolean z10, int i10) {
    }

    @androidx.media3.common.util.h1
    default void d0(C0437b c0437b, m1.k kVar, m1.k kVar2, int i10) {
    }

    @androidx.media3.common.util.h1
    default void e(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void e0(C0437b c0437b, androidx.media3.exoplayer.e eVar) {
    }

    @androidx.media3.common.util.h1
    default void f(C0437b c0437b, int i10, long j10, long j11) {
    }

    @androidx.media3.common.util.h1
    default void f0(C0437b c0437b, Exception exc) {
    }

    @androidx.media3.common.util.h1
    default void g(C0437b c0437b, Exception exc) {
    }

    @androidx.media3.common.util.h1
    default void g0(C0437b c0437b, float f10) {
    }

    @androidx.media3.common.util.h1
    default void h(C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var) {
    }

    @androidx.media3.common.util.h1
    default void h0(C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var, IOException iOException, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void i(C0437b c0437b, String str, long j10, long j11) {
    }

    @androidx.media3.common.util.h1
    default void i0(C0437b c0437b, long j10) {
    }

    @androidx.media3.common.util.h1
    default void j(C0437b c0437b, t4 t4Var) {
    }

    @androidx.media3.common.util.h1
    default void j0(C0437b c0437b, int i10, long j10, long j11) {
    }

    @androidx.media3.common.util.h1
    default void k(C0437b c0437b, Exception exc) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void k0(C0437b c0437b, String str, long j10) {
    }

    @androidx.media3.common.util.h1
    default void l(C0437b c0437b, @androidx.annotation.q0 androidx.media3.common.z0 z0Var, int i10) {
    }

    @androidx.media3.common.util.h1
    default void l0(C0437b c0437b, AudioSink.a aVar) {
    }

    @androidx.media3.common.util.h1
    default void m(C0437b c0437b, androidx.media3.exoplayer.e eVar) {
    }

    @androidx.media3.common.util.h1
    default void m0(C0437b c0437b, String str) {
    }

    @androidx.media3.common.util.h1
    default void n(C0437b c0437b, int i10, int i11) {
    }

    @androidx.media3.common.util.h1
    default void n0(C0437b c0437b, String str) {
    }

    @androidx.media3.common.util.h1
    default void o(C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var, int i10) {
    }

    @androidx.media3.common.util.h1
    default void o0(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void p(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void p0(C0437b c0437b, int i10, int i11, int i12, float f10) {
    }

    @androidx.media3.common.util.h1
    default void q(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    default void q0(C0437b c0437b, int i10, int i11, boolean z10) {
    }

    @androidx.media3.common.util.h1
    default void r(C0437b c0437b, m1.c cVar) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void r0(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void s(C0437b c0437b, Exception exc) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void s0(C0437b c0437b, androidx.media3.exoplayer.source.c0 c0Var, androidx.media3.exoplayer.source.g0 g0Var) {
    }

    @androidx.media3.common.util.h1
    default void t(C0437b c0437b, boolean z10) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void t0(C0437b c0437b, boolean z10, int i10) {
    }

    @androidx.media3.common.util.h1
    default void u(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    default void u0(C0437b c0437b, @androidx.annotation.q0 PlaybackException playbackException) {
    }

    @androidx.media3.common.util.h1
    default void v(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    default void v0(C0437b c0437b) {
    }

    @androidx.media3.common.util.h1
    default void w(C0437b c0437b, androidx.media3.common.m0 m0Var, @androidx.annotation.q0 androidx.media3.exoplayer.f fVar) {
    }

    @androidx.media3.common.util.h1
    default void w0(C0437b c0437b, long j10) {
    }

    @androidx.media3.common.util.h1
    default void x(C0437b c0437b, androidx.media3.common.l1 l1Var) {
    }

    @androidx.media3.common.util.h1
    default void x0(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    default void y(C0437b c0437b, AudioSink.a aVar) {
    }

    @androidx.media3.common.util.h1
    default void y0(C0437b c0437b, androidx.media3.common.text.e eVar) {
    }

    @androidx.media3.common.util.h1
    default void z(C0437b c0437b, int i10) {
    }

    @androidx.media3.common.util.h1
    default void z0(C0437b c0437b, String str, long j10, long j11) {
    }
}