package androidx.media3.common;

import android.os.Bundle;
import android.os.Looper;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.i0;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: Player.java */
/* JADX INFO: loaded from: classes3.dex */
public interface m1 {
    public static final int A = 1;
    public static final int A0 = 13;
    public static final int B = 0;
    public static final int B0 = 14;
    public static final int C = 1;
    public static final int C0 = 15;
    public static final int D = 2;
    public static final int D0 = 16;
    public static final int E = 3;
    public static final int E0 = 17;
    public static final int F = 0;

    @Deprecated
    public static final int F0 = 18;
    public static final int G = 1;
    public static final int G0 = 18;
    public static final int H = 2;

    @Deprecated
    public static final int H0 = 19;
    public static final int I = 3;
    public static final int I0 = 19;
    public static final int J = 4;
    public static final int J0 = 31;
    public static final int K = 5;
    public static final int K0 = 20;
    public static final int L = 6;
    public static final int L0 = 21;
    public static final int M = 7;
    public static final int M0 = 22;
    public static final int N = 8;
    public static final int N0 = 23;
    public static final int O = 9;
    public static final int O0 = 24;
    public static final int P = 10;

    @Deprecated
    public static final int P0 = 25;
    public static final int Q = 11;
    public static final int Q0 = 33;
    public static final int R = 12;

    @Deprecated
    public static final int R0 = 26;
    public static final int S = 13;
    public static final int S0 = 34;
    public static final int T = 14;
    public static final int T0 = 35;
    public static final int U = 15;
    public static final int U0 = 27;
    public static final int V = 16;
    public static final int V0 = 28;
    public static final int W = 17;
    public static final int W0 = 29;
    public static final int X = 18;
    public static final int X0 = 30;
    public static final int Y = 19;
    public static final int Y0 = 32;
    public static final int Z = 20;
    public static final int Z0 = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f48365a = 1;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f48366a0 = 21;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f48367b = 2;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f48368b0 = 22;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f48369c = 3;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f48370c0 = 23;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f48371d = 4;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f48372d0 = 24;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f48373e = 1;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f48374e0 = 25;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f48375f = 2;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f48376f0 = 26;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f48377g = 3;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f48378g0 = 27;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f48379h = 4;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f48380h0 = 28;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f48381i = 5;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f48382i0 = 29;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f48383j = 6;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f48384j0 = 30;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f48385k = 0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f48386k0 = 1;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f48387l = 1;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int f48388l0 = 2;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Deprecated
    public static final int f48389m = 2;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int f48390m0 = 3;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f48391n = 3;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f48392n0 = 4;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f48393o = 4;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f48394o0 = 5;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f48395p = 0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f48396p0 = 5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f48397q = 1;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f48398q0 = 6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f48399r = 2;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f48400r0 = 6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f48401s = 0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int f48402s0 = 7;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f48403t = 1;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int f48404t0 = 8;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f48405u = 2;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f48406u0 = 8;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final int f48407v = 3;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f48408v0 = 9;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f48409w = 4;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final int f48410w0 = 10;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final int f48411x = 5;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @androidx.media3.common.util.h1
    @Deprecated
    public static final int f48412x0 = 10;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f48413y = 6;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final int f48414y0 = 11;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int f48415z = 0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final int f48416z0 = 12;

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final c f48417b = new a().f();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f48418c = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i0 f48419a;

        /* JADX INFO: compiled from: Player.java */
        @androidx.media3.common.util.h1
        public static final class a {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final int[] f48420b = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 31, 20, 21, 22, 23, 24, 25, 33, 26, 34, 35, 27, 28, 29, 30, 32};

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final i0.b f48421a;

            @y5.a
            public a a(int i10) {
                this.f48421a.a(i10);
                return this;
            }

            @y5.a
            public a b(c cVar) {
                this.f48421a.b(cVar.f48419a);
                return this;
            }

            @y5.a
            public a c(int... iArr) {
                this.f48421a.c(iArr);
                return this;
            }

            @y5.a
            public a d() {
                this.f48421a.c(f48420b);
                return this;
            }

            @y5.a
            public a e(int i10, boolean z10) {
                this.f48421a.d(i10, z10);
                return this;
            }

            public c f() {
                return new c(this.f48421a.e());
            }

            @y5.a
            public a g(int i10) {
                this.f48421a.f(i10);
                return this;
            }

            @y5.a
            public a h(int... iArr) {
                this.f48421a.g(iArr);
                return this;
            }

            @y5.a
            public a i(int i10, boolean z10) {
                this.f48421a.h(i10, z10);
                return this;
            }

            public a() {
                this.f48421a = new i0.b();
            }

            private a(c cVar) {
                i0.b bVar = new i0.b();
                this.f48421a = bVar;
                bVar.b(cVar.f48419a);
            }
        }

        @androidx.media3.common.util.h1
        public static c e(Bundle bundle) {
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f48418c);
            if (integerArrayList == null) {
                return f48417b;
            }
            a aVar = new a();
            for (int i10 = 0; i10 < integerArrayList.size(); i10++) {
                aVar.a(integerArrayList.get(i10).intValue());
            }
            return aVar.f();
        }

        @androidx.media3.common.util.h1
        public a b() {
            return new a();
        }

        public boolean c(int i10) {
            return this.f48419a.a(i10);
        }

        public boolean d(int... iArr) {
            return this.f48419a.c(iArr);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof c) {
                return this.f48419a.equals(((c) obj).f48419a);
            }
            return false;
        }

        public int f(int i10) {
            return this.f48419a.d(i10);
        }

        public int g() {
            return this.f48419a.e();
        }

        @androidx.media3.common.util.h1
        public Bundle h() {
            Bundle bundle = new Bundle();
            ArrayList<Integer> arrayList = new ArrayList<>();
            for (int i10 = 0; i10 < this.f48419a.e(); i10++) {
                arrayList.add(Integer.valueOf(this.f48419a.d(i10)));
            }
            bundle.putIntegerArrayList(f48418c, arrayList);
            return bundle;
        }

        public int hashCode() {
            return this.f48419a.hashCode();
        }

        private c(i0 i0Var) {
            this.f48419a = i0Var;
        }
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final i0 f48422a;

        @androidx.media3.common.util.h1
        public f(i0 i0Var) {
            this.f48422a = i0Var;
        }

        public boolean a(int i10) {
            return this.f48422a.a(i10);
        }

        public boolean b(f fVar) {
            return this.f48422a.b(fVar.f48422a);
        }

        public boolean c(int... iArr) {
            return this.f48422a.c(iArr);
        }

        public int d(int i10) {
            return this.f48422a.d(i10);
        }

        public int e() {
            return this.f48422a.e();
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof f) {
                return this.f48422a.equals(((f) obj).f48422a);
            }
            return false;
        }

        public int hashCode() {
            return this.f48422a.hashCode();
        }
    }

    /* JADX INFO: compiled from: Player.java */
    public interface g {
        @androidx.media3.common.util.h1
        @Deprecated
        default void D(boolean z10) {
        }

        default void F(boolean z10) {
        }

        default void G(int i10, boolean z10) {
        }

        default void I(f1 f1Var) {
        }

        default void J(PlaybackException playbackException) {
        }

        default void L(c cVar) {
        }

        default void M(m1 m1Var, f fVar) {
        }

        default void P(o4 o4Var, int i10) {
        }

        default void Q(long j10) {
        }

        default void R(x4 x4Var) {
        }

        default void S(e0 e0Var) {
        }

        default void U(boolean z10, int i10) {
        }

        default void X(k kVar, k kVar2, int i10) {
        }

        default void Y(boolean z10) {
        }

        default void a(b5 b5Var) {
        }

        default void a0(int i10) {
        }

        @androidx.media3.common.util.h1
        default void b(int i10) {
        }

        default void b0(int i10) {
        }

        default void d0(long j10) {
        }

        default void e(boolean z10) {
        }

        default void e0(t4 t4Var) {
        }

        default void f0() {
        }

        default void g0(@androidx.annotation.q0 z0 z0Var, int i10) {
        }

        default void l0(int i10, int i11) {
        }

        @androidx.media3.common.util.h1
        @Deprecated
        default void o0(int i10) {
        }

        default void onRepeatModeChanged(int i10) {
        }

        default void p0(boolean z10) {
        }

        default void q0(float f10) {
        }

        default void r(l1 l1Var) {
        }

        default void r0(androidx.media3.common.h hVar) {
        }

        @androidx.media3.common.util.h1
        @Deprecated
        default void s(List<androidx.media3.common.text.a> list) {
        }

        @androidx.media3.common.util.h1
        @Deprecated
        default void w0(boolean z10, int i10) {
        }

        default void x(androidx.media3.common.text.e eVar) {
        }

        default void x0(f1 f1Var) {
        }

        default void y0(@androidx.annotation.q0 PlaybackException playbackException) {
        }

        @androidx.media3.common.util.h1
        default void z(g1 g1Var) {
        }

        default void z0(long j10) {
        }
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface h {
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface i {
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface j {
    }

    /* JADX INFO: compiled from: Player.java */
    public static final class k {

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f48423k = androidx.media3.common.util.r1.k1(0);

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private static final String f48424l = Integer.toString(1, 36);

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f48425m = Integer.toString(2, 36);

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f48426n = Integer.toString(3, 36);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @androidx.annotation.m1
        static final String f48427o = Integer.toString(4, 36);

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private static final String f48428p = Integer.toString(5, 36);

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private static final String f48429q = Integer.toString(6, 36);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        public final Object f48430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.media3.common.util.h1
        @Deprecated
        public final int f48431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f48432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        @androidx.media3.common.util.h1
        public final z0 f48433d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        public final Object f48434e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f48435f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final long f48436g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final long f48437h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final int f48438i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final int f48439j;

        @androidx.media3.common.util.h1
        @Deprecated
        public k(@androidx.annotation.q0 Object obj, int i10, @androidx.annotation.q0 Object obj2, int i11, long j10, long j11, int i12, int i13) {
            this(obj, i10, z0.f49329j, obj2, i11, j10, j11, i12, i13);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public static k c(Bundle bundle) {
            return d(bundle, 9);
        }

        @androidx.media3.common.util.h1
        public static k d(Bundle bundle, int i10) {
            int iMax = Math.max(0, bundle.getInt(f48423k, 0));
            Bundle bundle2 = bundle.getBundle(f48424l);
            return new k(null, iMax, bundle2 == null ? null : z0.c(bundle2, i10), null, Math.max(0, bundle.getInt(f48425m, 0)), bundle.getLong(f48426n, 0L), bundle.getLong(f48427o, 0L), bundle.getInt(f48428p, -1), bundle.getInt(f48429q, -1));
        }

        @androidx.media3.common.util.h1
        public boolean a(k kVar) {
            return this.f48432c == kVar.f48432c && this.f48435f == kVar.f48435f && this.f48436g == kVar.f48436g && this.f48437h == kVar.f48437h && this.f48438i == kVar.f48438i && this.f48439j == kVar.f48439j && Objects.equals(this.f48433d, kVar.f48433d);
        }

        @androidx.media3.common.util.h1
        public k b(boolean z10, boolean z11) {
            if (z10 && z11) {
                return this;
            }
            return new k(this.f48430a, z11 ? this.f48432c : 0, z10 ? this.f48433d : null, this.f48434e, z11 ? this.f48435f : 0, z10 ? this.f48436g : 0L, z10 ? this.f48437h : 0L, z10 ? this.f48438i : -1, z10 ? this.f48439j : -1);
        }

        @androidx.media3.common.util.h1
        @Deprecated
        public Bundle e() {
            return f(Integer.MAX_VALUE);
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && k.class == obj.getClass()) {
                k kVar = (k) obj;
                if (a(kVar) && Objects.equals(this.f48430a, kVar.f48430a) && Objects.equals(this.f48434e, kVar.f48434e)) {
                    return true;
                }
            }
            return false;
        }

        @androidx.media3.common.util.h1
        public Bundle f(int i10) {
            Bundle bundle = new Bundle();
            if (i10 < 3 || this.f48432c != 0) {
                bundle.putInt(f48423k, this.f48432c);
            }
            z0 z0Var = this.f48433d;
            if (z0Var != null) {
                bundle.putBundle(f48424l, z0Var.g(i10));
            }
            if (i10 < 3 || this.f48435f != 0) {
                bundle.putInt(f48425m, this.f48435f);
            }
            if (i10 < 3 || this.f48436g != 0) {
                bundle.putLong(f48426n, this.f48436g);
            }
            if (i10 < 3 || this.f48437h != 0) {
                bundle.putLong(f48427o, this.f48437h);
            }
            int i11 = this.f48438i;
            if (i11 != -1) {
                bundle.putInt(f48428p, i11);
            }
            int i12 = this.f48439j;
            if (i12 != -1) {
                bundle.putInt(f48429q, i12);
            }
            return bundle;
        }

        public int hashCode() {
            return Objects.hash(this.f48430a, Integer.valueOf(this.f48432c), this.f48433d, this.f48434e, Integer.valueOf(this.f48435f), Long.valueOf(this.f48436g), Long.valueOf(this.f48437h), Integer.valueOf(this.f48438i), Integer.valueOf(this.f48439j));
        }

        public String toString() {
            String str = "mediaItem=" + this.f48432c + ", period=" + this.f48435f + ", pos=" + this.f48436g;
            if (this.f48438i == -1) {
                return str;
            }
            StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, ", contentPos=");
            sbA.append(this.f48437h);
            sbA.append(", adGroup=");
            sbA.append(this.f48438i);
            sbA.append(", ad=");
            sbA.append(this.f48439j);
            return sbA.toString();
        }

        @androidx.media3.common.util.h1
        public k(@androidx.annotation.q0 Object obj, int i10, @androidx.annotation.q0 z0 z0Var, @androidx.annotation.q0 Object obj2, int i11, long j10, long j11, int i12, int i13) {
            com.google.common.base.j0.d(i10 >= 0);
            com.google.common.base.j0.d(i11 >= 0);
            this.f48430a = obj;
            this.f48431b = i10;
            this.f48432c = i10;
            this.f48433d = z0Var;
            this.f48434e = obj2;
            this.f48435f = i11;
            this.f48436g = j10;
            this.f48437h = j11;
            this.f48438i = i12;
            this.f48439j = i13;
        }
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface l {
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface m {
    }

    /* JADX INFO: compiled from: Player.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface n {
    }

    e0 A0();

    @Deprecated
    void B2(@androidx.annotation.g0(from = 0) int i10);

    int C0();

    void C1(int i10);

    void D2();

    void E(List<z0> list, boolean z10);

    void E1(z0 z0Var);

    f1 E2();

    void F0(List<z0> list, int i10, long j10);

    androidx.media3.common.text.e F1();

    long F2();

    void G0(int i10);

    int G1();

    long H0();

    void H1(g gVar);

    void I(int i10);

    void J(@androidx.annotation.q0 SurfaceView surfaceView);

    boolean J0();

    f1 K0();

    boolean K1();

    void L(f1 f1Var);

    void L1(g gVar);

    boolean M();

    int M1();

    o4 N1();

    void O(int i10, int i11);

    void O0(t4 t4Var);

    Looper O1();

    void P(@androidx.annotation.q0 SurfaceHolder surfaceHolder);

    void Q0(int i10, int i11);

    void Q1();

    void R();

    void R1(@androidx.annotation.q0 TextureView textureView);

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    Object S();

    boolean S0();

    void U(z0 z0Var);

    void V();

    void V1(int i10, z0 z0Var);

    x4 W();

    long W0();

    void W1(int i10, long j10);

    void X0();

    c X1();

    boolean Y();

    b5 Y1();

    boolean a();

    int a0();

    void a1(List<z0> list);

    @androidx.annotation.x(from = 0.0d, to = 1.0d)
    float a2();

    long b();

    boolean b0(int i10);

    long b1();

    void b2(@androidx.annotation.g0(from = 0) int i10, int i11);

    void c(l1 l1Var);

    boolean c1();

    l1 d();

    @Deprecated
    void d0(boolean z10);

    boolean d2();

    @androidx.annotation.q0
    PlaybackException e();

    void e1(boolean z10, int i10);

    androidx.media3.common.h f();

    void f1();

    void g(@androidx.annotation.x(from = 0.0d, to = 1.0d) float f10);

    void g0();

    void g1(@androidx.annotation.q0 Surface surface);

    void g2();

    int getPlaybackState();

    int getRepeatMode();

    @androidx.annotation.q0
    z0 h1();

    long h2();

    @Deprecated
    void i0();

    @androidx.annotation.g0(from = 0, to = 100)
    int i1();

    int j1();

    void j2(int i10, List<z0> list);

    void k(int i10, z0 z0Var);

    t4 k0();

    @androidx.media3.common.util.h1
    @Deprecated
    boolean k1();

    @androidx.media3.common.util.h1
    @Deprecated
    int k2();

    boolean l();

    void l0(@androidx.annotation.q0 SurfaceHolder surfaceHolder);

    void l1();

    void m1();

    long m2();

    @androidx.annotation.g0(from = 0)
    int n0();

    @Deprecated
    void n1();

    void n2(z0 z0Var, boolean z10);

    long o0();

    void p(int i10, int i11, List<z0> list);

    boolean p0();

    @androidx.media3.common.util.h1
    @Deprecated
    boolean p1();

    void pause();

    void play();

    void prepare();

    void q0(boolean z10);

    @androidx.media3.common.util.h1
    androidx.media3.common.util.v0 q1();

    void q2(z0 z0Var, long j10);

    void r(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10);

    void release();

    @androidx.media3.common.util.h1
    default int s() {
        return 0;
    }

    z0 s0(int i10);

    void s1(int i10);

    int s2();

    void seekTo(long j10);

    void setRepeatMode(int i10);

    void stop();

    long t0();

    int t1();

    @androidx.media3.common.util.h1
    @Deprecated
    int t2();

    void v(@androidx.annotation.q0 Surface surface);

    void v2(@androidx.annotation.q0 SurfaceView surfaceView);

    boolean w();

    long w0();

    @androidx.media3.common.util.h1
    @Deprecated
    int w1();

    @androidx.media3.common.util.h1
    @Deprecated
    boolean w2();

    long x();

    int x0();

    void x1();

    void x2(int i10, int i11, int i12);

    void y0(@androidx.annotation.q0 TextureView textureView);

    void y2(List<z0> list);

    void z0(androidx.media3.common.h hVar, boolean z10);

    void z1(boolean z10);

    boolean z2();
}