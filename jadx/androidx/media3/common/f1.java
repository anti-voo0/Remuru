package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.common.collect.k6;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: MediaMetadata.java */
/* JADX INFO: loaded from: classes3.dex */
public final class f1 {

    @Deprecated
    public static final int A0 = 3;

    @Deprecated
    public static final int B0 = 4;

    @Deprecated
    public static final int C0 = 5;

    @Deprecated
    public static final int D0 = 6;
    public static final int E0 = 0;
    public static final int F0 = 1;
    public static final int G0 = 2;
    public static final int H0 = 3;
    public static final int I0 = 4;
    public static final int J0 = 5;
    private static final int J1 = 500000;
    public static final int K0 = 6;
    public static final int L0 = 7;
    public static final int M = 0;
    public static final int M0 = 8;
    public static final int N = 1;
    public static final int N0 = 9;
    public static final int O = 2;
    public static final int O0 = 10;
    public static final int P = 3;
    public static final int P0 = 11;
    public static final int Q = 4;
    public static final int Q0 = 12;
    public static final int R = 5;
    public static final int R0 = 13;
    public static final int S = 6;
    public static final int S0 = 14;
    public static final int T = 7;
    public static final int T0 = 15;
    public static final int U = 8;
    public static final int U0 = 16;
    public static final int V = 9;
    public static final int V0 = 17;
    public static final int W = 10;
    public static final int W0 = 18;
    public static final int X = 11;
    public static final int X0 = 19;
    public static final int Y = 12;
    public static final int Y0 = 20;
    public static final int Z = 13;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f47880a0 = 14;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f47882b0 = 15;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f47884c0 = 16;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final int f47886d0 = 17;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final int f47888e0 = 18;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final int f47890f0 = 19;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final int f47892g0 = 20;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final int f47894h0 = 21;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final int f47896i0 = 22;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int f47898j0 = 23;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final int f47900k0 = 24;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final int f47902l0 = 25;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final int f47904m0 = 26;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final int f47906n0 = 27;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final int f47908o0 = 28;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final int f47910p0 = 29;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final int f47912q0 = 30;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final int f47914r0 = 31;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final int f47916s0 = 32;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final int f47918t0 = 33;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final int f47920u0 = 34;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final int f47922v0 = 35;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    @Deprecated
    public static final int f47924w0 = -1;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    @Deprecated
    public static final int f47926x0 = 0;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    @Deprecated
    public static final int f47928y0 = 1;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    @Deprecated
    public static final int f47930z0 = 2;

    @androidx.annotation.q0
    public final CharSequence A;

    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    public final CharSequence B;

    @androidx.annotation.q0
    public final CharSequence C;

    @androidx.annotation.q0
    public final CharSequence D;

    @androidx.annotation.q0
    public final Integer E;

    @androidx.annotation.q0
    public final Integer F;

    @androidx.annotation.q0
    public final CharSequence G;

    @androidx.annotation.q0
    public final CharSequence H;

    @androidx.annotation.q0
    public final CharSequence I;

    @androidx.annotation.q0
    public final Integer J;

    @androidx.annotation.q0
    public final Bundle K;

    @androidx.media3.common.util.h1
    public final k6<String> L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47935d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47936e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47937f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @androidx.annotation.q0
    public final CharSequence f47938g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @androidx.annotation.q0
    public final Long f47939h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @androidx.annotation.q0
    public final p1 f47940i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @androidx.annotation.q0
    public final p1 f47941j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @androidx.annotation.q0
    public final byte[] f47942k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @androidx.annotation.q0
    private p f47943l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47944m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @androidx.annotation.q0
    public final Uri f47945n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47946o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47947p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @androidx.annotation.q0
    @Deprecated
    public final Integer f47948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @androidx.annotation.q0
    public final Boolean f47949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @androidx.annotation.q0
    public final Boolean f47950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @androidx.annotation.q0
    @androidx.media3.common.util.h1
    @Deprecated
    public final Integer f47951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47953v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47954w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47955x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47956y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @androidx.annotation.q0
    public final Integer f47957z;
    public static final f1 Z0 = new b().L();

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    private static final String f47881a1 = androidx.media3.common.util.r1.k1(0);

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private static final String f47883b1 = Integer.toString(1, 36);

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    private static final String f47885c1 = Integer.toString(2, 36);

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    private static final String f47887d1 = Integer.toString(3, 36);

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    private static final String f47889e1 = Integer.toString(4, 36);

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    private static final String f47891f1 = Integer.toString(5, 36);

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    private static final String f47893g1 = Integer.toString(6, 36);

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    private static final String f47895h1 = Integer.toString(8, 36);

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private static final String f47897i1 = Integer.toString(9, 36);

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    private static final String f47899j1 = Integer.toString(10, 36);

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    private static final String f47901k1 = Integer.toString(11, 36);

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    private static final String f47903l1 = Integer.toString(12, 36);

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    private static final String f47905m1 = Integer.toString(13, 36);

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    private static final String f47907n1 = Integer.toString(14, 36);

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    private static final String f47909o1 = Integer.toString(15, 36);

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private static final String f47911p1 = Integer.toString(16, 36);

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    private static final String f47913q1 = Integer.toString(17, 36);

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    private static final String f47915r1 = Integer.toString(18, 36);

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    private static final String f47917s1 = Integer.toString(19, 36);

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    private static final String f47919t1 = Integer.toString(20, 36);

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    private static final String f47921u1 = Integer.toString(21, 36);

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private static final String f47923v1 = Integer.toString(22, 36);

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    private static final String f47925w1 = Integer.toString(23, 36);

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private static final String f47927x1 = Integer.toString(24, 36);

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private static final String f47929y1 = Integer.toString(25, 36);

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    private static final String f47931z1 = Integer.toString(26, 36);
    private static final String A1 = Integer.toString(27, 36);
    private static final String B1 = Integer.toString(28, 36);
    private static final String C1 = Integer.toString(29, 36);
    private static final String D1 = Integer.toString(30, 36);
    private static final String E1 = Integer.toString(31, 36);
    private static final String F1 = Integer.toString(32, 36);
    private static final String G1 = Integer.toString(33, 36);
    private static final String H1 = Integer.toString(34, 36);
    private static final String I1 = Integer.toString(1000, 36);

    /* JADX INFO: compiled from: MediaMetadata.java */
    public static final class b {

        @androidx.annotation.q0
        private CharSequence A;

        @androidx.annotation.q0
        private CharSequence B;

        @androidx.annotation.q0
        private CharSequence C;

        @androidx.annotation.q0
        private Integer D;

        @androidx.annotation.q0
        private Integer E;

        @androidx.annotation.q0
        private CharSequence F;

        @androidx.annotation.q0
        private CharSequence G;

        @androidx.annotation.q0
        private CharSequence H;

        @androidx.annotation.q0
        private Integer I;

        @androidx.annotation.q0
        private Bundle J;
        private k6<String> K;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47958a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47959b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47960c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47961d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47962e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47963f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47964g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        @androidx.annotation.q0
        private Long f47965h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        @androidx.annotation.q0
        private p1 f47966i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @androidx.annotation.q0
        private p1 f47967j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @androidx.annotation.q0
        private byte[] f47968k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        @androidx.annotation.q0
        private p f47969l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47970m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        @androidx.annotation.q0
        private Uri f47971n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47972o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47973p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47974q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        @androidx.annotation.q0
        private Boolean f47975r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        @androidx.annotation.q0
        private Boolean f47976s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47977t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47978u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47979v;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47980w;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47981x;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        @androidx.annotation.q0
        private Integer f47982y;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        @androidx.annotation.q0
        private CharSequence f47983z;

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public b A0(@androidx.annotation.q0 Integer num) {
            this.f47977t = num;
            return this;
        }

        public f1 L() {
            return new f1(this);
        }

        @y5.a
        public b M(byte[] bArr, int i10) {
            if (this.f47968k != null && i10 != 3 && Objects.equals(this.f47970m, 3)) {
                return this;
            }
            this.f47968k = (byte[]) bArr.clone();
            this.f47969l = null;
            this.f47970m = Integer.valueOf(i10);
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b N(@androidx.annotation.q0 f1 f1Var) {
            if (f1Var != null) {
                CharSequence charSequence = f1Var.f47932a;
                if (charSequence != null) {
                    this.f47958a = charSequence;
                }
                CharSequence charSequence2 = f1Var.f47933b;
                if (charSequence2 != null) {
                    this.f47959b = charSequence2;
                }
                CharSequence charSequence3 = f1Var.f47934c;
                if (charSequence3 != null) {
                    this.f47960c = charSequence3;
                }
                CharSequence charSequence4 = f1Var.f47935d;
                if (charSequence4 != null) {
                    this.f47961d = charSequence4;
                }
                CharSequence charSequence5 = f1Var.f47936e;
                if (charSequence5 != null) {
                    this.f47962e = charSequence5;
                }
                CharSequence charSequence6 = f1Var.f47937f;
                if (charSequence6 != null) {
                    this.f47963f = charSequence6;
                }
                CharSequence charSequence7 = f1Var.f47938g;
                if (charSequence7 != null) {
                    this.f47964g = charSequence7;
                }
                Long l10 = f1Var.f47939h;
                if (l10 != null) {
                    d0(l10);
                }
                p1 p1Var = f1Var.f47940i;
                if (p1Var != null) {
                    this.f47966i = p1Var;
                }
                p1 p1Var2 = f1Var.f47941j;
                if (p1Var2 != null) {
                    this.f47967j = p1Var2;
                }
                Uri uri = f1Var.f47945n;
                if (uri != null || f1Var.f47942k != null) {
                    this.f47971n = uri;
                    U(f1Var.f47942k, f1Var.f47944m);
                    this.f47969l = f1Var.f47943l;
                }
                Integer num = f1Var.f47946o;
                if (num != null) {
                    this.f47972o = num;
                }
                Integer num2 = f1Var.f47947p;
                if (num2 != null) {
                    this.f47973p = num2;
                }
                Integer num3 = f1Var.f47948q;
                if (num3 != null) {
                    this.f47974q = num3;
                }
                Boolean bool = f1Var.f47949r;
                if (bool != null) {
                    this.f47975r = bool;
                }
                Boolean bool2 = f1Var.f47950s;
                if (bool2 != null) {
                    this.f47976s = bool2;
                }
                Integer num4 = f1Var.f47951t;
                if (num4 != null) {
                    this.f47977t = num4;
                }
                Integer num5 = f1Var.f47952u;
                if (num5 != null) {
                    this.f47977t = num5;
                }
                Integer num6 = f1Var.f47953v;
                if (num6 != null) {
                    this.f47978u = num6;
                }
                Integer num7 = f1Var.f47954w;
                if (num7 != null) {
                    this.f47979v = num7;
                }
                Integer num8 = f1Var.f47955x;
                if (num8 != null) {
                    this.f47980w = num8;
                }
                Integer num9 = f1Var.f47956y;
                if (num9 != null) {
                    this.f47981x = num9;
                }
                Integer num10 = f1Var.f47957z;
                if (num10 != null) {
                    this.f47982y = num10;
                }
                CharSequence charSequence8 = f1Var.A;
                if (charSequence8 != null) {
                    this.f47983z = charSequence8;
                }
                CharSequence charSequence9 = f1Var.C;
                if (charSequence9 != null) {
                    this.B = charSequence9;
                }
                CharSequence charSequence10 = f1Var.D;
                if (charSequence10 != null) {
                    this.C = charSequence10;
                }
                Integer num11 = f1Var.E;
                if (num11 != null) {
                    this.D = num11;
                }
                Integer num12 = f1Var.F;
                if (num12 != null) {
                    this.E = num12;
                }
                CharSequence charSequence11 = f1Var.G;
                if (charSequence11 != null) {
                    this.F = charSequence11;
                }
                CharSequence charSequence12 = f1Var.H;
                if (charSequence12 != null) {
                    this.G = charSequence12;
                }
                CharSequence charSequence13 = f1Var.I;
                if (charSequence13 != null) {
                    this.H = charSequence13;
                }
                Integer num13 = f1Var.J;
                if (num13 != null) {
                    this.I = num13;
                }
                Bundle bundle = f1Var.K;
                if (bundle != null) {
                    this.J = bundle;
                }
                if (!f1Var.L.isEmpty()) {
                    t0(f1Var.L);
                }
            }
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b O(g1 g1Var) {
            for (int i10 = 0; i10 < g1Var.j(); i10++) {
                g1Var.e(i10).c(this);
            }
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b P(List<g1> list) {
            for (int i10 = 0; i10 < list.size(); i10++) {
                g1 g1Var = list.get(i10);
                for (int i11 = 0; i11 < g1Var.j(); i11++) {
                    g1Var.e(i11).c(this);
                }
            }
            return this;
        }

        @y5.a
        public b Q(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47961d = charSequence;
            return this;
        }

        @y5.a
        public b R(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47960c = charSequence;
            return this;
        }

        @y5.a
        public b S(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47959b = charSequence;
            return this;
        }

        @androidx.media3.common.util.h1
        @Deprecated
        @y5.a
        public b T(@androidx.annotation.q0 byte[] bArr) {
            U(bArr, null);
            return this;
        }

        @y5.a
        public b U(@androidx.annotation.q0 byte[] bArr, @androidx.annotation.q0 Integer num) {
            this.f47968k = bArr == null ? null : (byte[]) bArr.clone();
            this.f47969l = null;
            this.f47970m = num;
            return this;
        }

        @y5.a
        public b V(@androidx.annotation.q0 Uri uri) {
            this.f47971n = uri;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b W(@androidx.annotation.q0 CharSequence charSequence) {
            this.A = charSequence;
            return this;
        }

        @y5.a
        public b X(@androidx.annotation.q0 CharSequence charSequence) {
            this.G = charSequence;
            return this;
        }

        @y5.a
        public b Y(@androidx.annotation.q0 CharSequence charSequence) {
            this.B = charSequence;
            return this;
        }

        @y5.a
        public b Z(@androidx.annotation.q0 CharSequence charSequence) {
            this.C = charSequence;
            return this;
        }

        @y5.a
        public b a0(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47964g = charSequence;
            return this;
        }

        @y5.a
        public b b0(@androidx.annotation.q0 Integer num) {
            this.D = num;
            return this;
        }

        @y5.a
        public b c0(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47962e = charSequence;
            return this;
        }

        @y5.a
        public b d0(@androidx.annotation.q0 Long l10) {
            com.google.common.base.j0.d(l10 == null || l10.longValue() >= 0);
            this.f47965h = l10;
            return this;
        }

        @y5.a
        public b e0(@androidx.annotation.q0 Bundle bundle) {
            this.J = bundle;
            return this;
        }

        @Deprecated
        @y5.a
        public b f0(@androidx.annotation.q0 Integer num) {
            this.f47974q = num;
            return this;
        }

        @y5.a
        public b g0(@androidx.annotation.q0 CharSequence charSequence) {
            this.F = charSequence;
            return this;
        }

        @y5.a
        public b h0(@androidx.annotation.q0 Boolean bool) {
            this.f47975r = bool;
            return this;
        }

        @y5.a
        public b i0(@androidx.annotation.q0 Boolean bool) {
            this.f47976s = bool;
            return this;
        }

        @y5.a
        public b j0(@androidx.annotation.q0 Integer num) {
            this.I = num;
            return this;
        }

        @y5.a
        public b k0(@androidx.annotation.q0 p1 p1Var) {
            this.f47967j = p1Var;
            return this;
        }

        @y5.a
        public b l0(@androidx.annotation.q0 @androidx.annotation.g0(from = 1, to = 31) Integer num) {
            this.f47979v = num;
            return this;
        }

        @y5.a
        public b m0(@androidx.annotation.q0 @androidx.annotation.g0(from = 1, to = 12) Integer num) {
            this.f47978u = num;
            return this;
        }

        @y5.a
        public b n0(@androidx.annotation.q0 Integer num) {
            this.f47977t = num;
            return this;
        }

        @y5.a
        public b o0(@androidx.annotation.q0 @androidx.annotation.g0(from = 1, to = 31) Integer num) {
            this.f47982y = num;
            return this;
        }

        @y5.a
        public b p0(@androidx.annotation.q0 @androidx.annotation.g0(from = 1, to = 12) Integer num) {
            this.f47981x = num;
            return this;
        }

        @y5.a
        public b q0(@androidx.annotation.q0 Integer num) {
            this.f47980w = num;
            return this;
        }

        @y5.a
        public b r0(@androidx.annotation.q0 CharSequence charSequence) {
            this.H = charSequence;
            return this;
        }

        @y5.a
        public b s0(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47963f = charSequence;
            return this;
        }

        @androidx.media3.common.util.h1
        @y5.a
        public b t0(List<String> list) {
            this.K = k6.z(list);
            return this;
        }

        @y5.a
        public b u0(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47958a = charSequence;
            return this;
        }

        @y5.a
        public b v0(@androidx.annotation.q0 Integer num) {
            this.E = num;
            return this;
        }

        @y5.a
        public b w0(@androidx.annotation.q0 Integer num) {
            this.f47973p = num;
            return this;
        }

        @y5.a
        public b x0(@androidx.annotation.q0 Integer num) {
            this.f47972o = num;
            return this;
        }

        @y5.a
        public b y0(@androidx.annotation.q0 p1 p1Var) {
            this.f47966i = p1Var;
            return this;
        }

        @y5.a
        public b z0(@androidx.annotation.q0 CharSequence charSequence) {
            this.f47983z = charSequence;
            return this;
        }

        public b() {
            this.K = k6.I();
        }

        private b(f1 f1Var) {
            this.f47958a = f1Var.f47932a;
            this.f47959b = f1Var.f47933b;
            this.f47960c = f1Var.f47934c;
            this.f47961d = f1Var.f47935d;
            this.f47962e = f1Var.f47936e;
            this.f47963f = f1Var.f47937f;
            this.f47964g = f1Var.f47938g;
            this.f47965h = f1Var.f47939h;
            this.f47966i = f1Var.f47940i;
            this.f47967j = f1Var.f47941j;
            this.f47968k = f1Var.f47942k;
            this.f47969l = f1Var.f47943l;
            this.f47970m = f1Var.f47944m;
            this.f47971n = f1Var.f47945n;
            this.f47972o = f1Var.f47946o;
            this.f47973p = f1Var.f47947p;
            this.f47974q = f1Var.f47948q;
            this.f47975r = f1Var.f47949r;
            this.f47976s = f1Var.f47950s;
            this.f47977t = f1Var.f47952u;
            this.f47978u = f1Var.f47953v;
            this.f47979v = f1Var.f47954w;
            this.f47980w = f1Var.f47955x;
            this.f47981x = f1Var.f47956y;
            this.f47982y = f1Var.f47957z;
            this.f47983z = f1Var.A;
            this.A = f1Var.B;
            this.B = f1Var.C;
            this.C = f1Var.D;
            this.D = f1Var.E;
            this.E = f1Var.F;
            this.F = f1Var.G;
            this.G = f1Var.H;
            this.H = f1Var.I;
            this.I = f1Var.J;
            this.K = f1Var.L;
            this.J = f1Var.K;
        }
    }

    /* JADX INFO: compiled from: MediaMetadata.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Deprecated
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface c {
    }

    /* JADX INFO: compiled from: MediaMetadata.java */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    /* JADX INFO: compiled from: MediaMetadata.java */
    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public static f1 c(Bundle bundle) {
        return d(bundle, 9);
    }

    @androidx.media3.common.util.h1
    public static f1 d(Bundle bundle, int i10) {
        Bundle bundle2;
        Bundle bundle3;
        b bVar = new b();
        bVar.u0(bundle.getCharSequence(f47881a1));
        bVar.S(bundle.getCharSequence(f47883b1));
        bVar.R(bundle.getCharSequence(f47885c1));
        bVar.Q(bundle.getCharSequence(f47887d1));
        bVar.c0(bundle.getCharSequence(f47889e1));
        bVar.s0(bundle.getCharSequence(f47891f1));
        bVar.a0(bundle.getCharSequence(f47893g1));
        bVar.V((Uri) bundle.getParcelable(f47901k1));
        bVar.z0(bundle.getCharSequence(f47923v1));
        bVar.Y(bundle.getCharSequence(f47925w1));
        bVar.Z(bundle.getCharSequence(f47927x1));
        bVar.g0(bundle.getCharSequence(A1));
        bVar.X(bundle.getCharSequence(B1));
        bVar.r0(bundle.getCharSequence(D1));
        bVar.e0(androidx.media3.common.util.r1.D(bundle.getBundle(I1)));
        String str = f47899j1;
        if (bundle.containsKey(str)) {
            String str2 = C1;
            Integer numValueOf = bundle.containsKey(str2) ? Integer.valueOf(bundle.getInt(str2)) : null;
            if (i10 >= 9) {
                Bundle bundle4 = bundle.getBundle(str);
                if (bundle4 != null) {
                    bVar.U(p.d(bundle4), numValueOf);
                }
            } else {
                bVar.U(bundle.getByteArray(str), numValueOf);
            }
        }
        String str3 = f47895h1;
        if (bundle.containsKey(str3) && (bundle3 = bundle.getBundle(str3)) != null) {
            bVar.y0(p1.a(bundle3));
        }
        String str4 = f47897i1;
        if (bundle.containsKey(str4) && (bundle2 = bundle.getBundle(str4)) != null) {
            bVar.k0(p1.a(bundle2));
        }
        String str5 = G1;
        if (bundle.containsKey(str5)) {
            bVar.d0(Long.valueOf(bundle.getLong(str5)));
        }
        String str6 = f47903l1;
        if (bundle.containsKey(str6)) {
            bVar.x0(Integer.valueOf(bundle.getInt(str6)));
        }
        String str7 = f47905m1;
        if (bundle.containsKey(str7)) {
            bVar.w0(Integer.valueOf(bundle.getInt(str7)));
        }
        String str8 = f47907n1;
        if (bundle.containsKey(str8)) {
            bVar.f0(Integer.valueOf(bundle.getInt(str8)));
        }
        String str9 = F1;
        if (bundle.containsKey(str9)) {
            bVar.h0(Boolean.valueOf(bundle.getBoolean(str9)));
        }
        String str10 = f47909o1;
        if (bundle.containsKey(str10)) {
            bVar.i0(Boolean.valueOf(bundle.getBoolean(str10)));
        }
        String str11 = f47911p1;
        if (bundle.containsKey(str11)) {
            bVar.n0(Integer.valueOf(bundle.getInt(str11)));
        }
        String str12 = f47913q1;
        if (bundle.containsKey(str12)) {
            bVar.m0(Integer.valueOf(bundle.getInt(str12)));
        }
        String str13 = f47915r1;
        if (bundle.containsKey(str13)) {
            bVar.l0(Integer.valueOf(bundle.getInt(str13)));
        }
        String str14 = f47917s1;
        if (bundle.containsKey(str14)) {
            bVar.q0(Integer.valueOf(bundle.getInt(str14)));
        }
        String str15 = f47919t1;
        if (bundle.containsKey(str15)) {
            bVar.p0(Integer.valueOf(bundle.getInt(str15)));
        }
        String str16 = f47921u1;
        if (bundle.containsKey(str16)) {
            bVar.o0(Integer.valueOf(bundle.getInt(str16)));
        }
        String str17 = f47929y1;
        if (bundle.containsKey(str17)) {
            bVar.b0(Integer.valueOf(bundle.getInt(str17)));
        }
        String str18 = f47931z1;
        if (bundle.containsKey(str18)) {
            bVar.v0(Integer.valueOf(bundle.getInt(str18)));
        }
        String str19 = E1;
        if (bundle.containsKey(str19)) {
            bVar.j0(Integer.valueOf(bundle.getInt(str19)));
        }
        ArrayList<String> stringArrayList = bundle.getStringArrayList(H1);
        if (stringArrayList != null) {
            bVar.t0(stringArrayList);
        }
        return bVar.L();
    }

    private static int e(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
                return 1;
            case 20:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            default:
                return 0;
            case 21:
                return 2;
            case 22:
                return 3;
            case 23:
                return 4;
            case 24:
                return 5;
            case 25:
                return 6;
        }
    }

    private static int f(int i10) {
        switch (i10) {
            case 1:
                return 0;
            case 2:
                return 21;
            case 3:
                return 22;
            case 4:
                return 23;
            case 5:
                return 24;
            case 6:
                return 25;
            default:
                return 20;
        }
    }

    public b b() {
        return new b();
    }

    public boolean equals(@androidx.annotation.q0 Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f1.class == obj.getClass()) {
            f1 f1Var = (f1) obj;
            if (TextUtils.equals(this.f47932a, f1Var.f47932a) && TextUtils.equals(this.f47933b, f1Var.f47933b) && TextUtils.equals(this.f47934c, f1Var.f47934c) && TextUtils.equals(this.f47935d, f1Var.f47935d) && TextUtils.equals(this.f47936e, f1Var.f47936e) && TextUtils.equals(this.f47937f, f1Var.f47937f) && TextUtils.equals(this.f47938g, f1Var.f47938g) && Objects.equals(this.f47939h, f1Var.f47939h) && Objects.equals(this.f47940i, f1Var.f47940i) && Objects.equals(this.f47941j, f1Var.f47941j) && Arrays.equals(this.f47942k, f1Var.f47942k) && Objects.equals(this.f47944m, f1Var.f47944m) && Objects.equals(this.f47945n, f1Var.f47945n) && Objects.equals(this.f47946o, f1Var.f47946o) && Objects.equals(this.f47947p, f1Var.f47947p) && Objects.equals(this.f47948q, f1Var.f47948q) && Objects.equals(this.f47949r, f1Var.f47949r) && Objects.equals(this.f47950s, f1Var.f47950s) && Objects.equals(this.f47952u, f1Var.f47952u) && Objects.equals(this.f47953v, f1Var.f47953v) && Objects.equals(this.f47954w, f1Var.f47954w) && Objects.equals(this.f47955x, f1Var.f47955x) && Objects.equals(this.f47956y, f1Var.f47956y) && Objects.equals(this.f47957z, f1Var.f47957z) && TextUtils.equals(this.A, f1Var.A) && TextUtils.equals(this.C, f1Var.C) && TextUtils.equals(this.D, f1Var.D) && Objects.equals(this.E, f1Var.E) && Objects.equals(this.F, f1Var.F) && TextUtils.equals(this.G, f1Var.G) && TextUtils.equals(this.H, f1Var.H) && TextUtils.equals(this.I, f1Var.I) && Objects.equals(this.J, f1Var.J) && Objects.equals(this.L, f1Var.L)) {
                if ((this.K == null) == (f1Var.K == null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @androidx.media3.common.util.h1
    @Deprecated
    public Bundle g() {
        return h(9);
    }

    @androidx.media3.common.util.h1
    public Bundle h(int i10) {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.f47932a;
        if (charSequence != null) {
            bundle.putCharSequence(f47881a1, charSequence);
        }
        CharSequence charSequence2 = this.f47933b;
        if (charSequence2 != null) {
            bundle.putCharSequence(f47883b1, charSequence2);
        }
        CharSequence charSequence3 = this.f47934c;
        if (charSequence3 != null) {
            bundle.putCharSequence(f47885c1, charSequence3);
        }
        CharSequence charSequence4 = this.f47935d;
        if (charSequence4 != null) {
            bundle.putCharSequence(f47887d1, charSequence4);
        }
        CharSequence charSequence5 = this.f47936e;
        if (charSequence5 != null) {
            bundle.putCharSequence(f47889e1, charSequence5);
        }
        CharSequence charSequence6 = this.f47937f;
        if (charSequence6 != null) {
            bundle.putCharSequence(f47891f1, charSequence6);
        }
        CharSequence charSequence7 = this.f47938g;
        if (charSequence7 != null) {
            bundle.putCharSequence(f47893g1, charSequence7);
        }
        Long l10 = this.f47939h;
        if (l10 != null) {
            bundle.putLong(G1, l10.longValue());
        }
        byte[] bArr = this.f47942k;
        if (bArr != null) {
            if (i10 >= 9) {
                if (this.f47943l == null) {
                    this.f47943l = new p(this.f47942k);
                }
                bundle.putBundle(f47899j1, this.f47943l.e());
            } else if (bArr.length <= J1) {
                bundle.putByteArray(f47899j1, bArr);
            }
        }
        Uri uri = this.f47945n;
        if (uri != null) {
            bundle.putParcelable(f47901k1, uri);
        }
        CharSequence charSequence8 = this.A;
        if (charSequence8 != null) {
            bundle.putCharSequence(f47923v1, charSequence8);
        }
        CharSequence charSequence9 = this.C;
        if (charSequence9 != null) {
            bundle.putCharSequence(f47925w1, charSequence9);
        }
        CharSequence charSequence10 = this.D;
        if (charSequence10 != null) {
            bundle.putCharSequence(f47927x1, charSequence10);
        }
        CharSequence charSequence11 = this.G;
        if (charSequence11 != null) {
            bundle.putCharSequence(A1, charSequence11);
        }
        CharSequence charSequence12 = this.H;
        if (charSequence12 != null) {
            bundle.putCharSequence(B1, charSequence12);
        }
        CharSequence charSequence13 = this.I;
        if (charSequence13 != null) {
            bundle.putCharSequence(D1, charSequence13);
        }
        p1 p1Var = this.f47940i;
        if (p1Var != null) {
            bundle.putBundle(f47895h1, p1Var.c());
        }
        p1 p1Var2 = this.f47941j;
        if (p1Var2 != null) {
            bundle.putBundle(f47897i1, p1Var2.c());
        }
        Integer num = this.f47946o;
        if (num != null) {
            bundle.putInt(f47903l1, num.intValue());
        }
        Integer num2 = this.f47947p;
        if (num2 != null) {
            bundle.putInt(f47905m1, num2.intValue());
        }
        Integer num3 = this.f47948q;
        if (num3 != null) {
            bundle.putInt(f47907n1, num3.intValue());
        }
        Boolean bool = this.f47949r;
        if (bool != null) {
            bundle.putBoolean(F1, bool.booleanValue());
        }
        Boolean bool2 = this.f47950s;
        if (bool2 != null) {
            bundle.putBoolean(f47909o1, bool2.booleanValue());
        }
        Integer num4 = this.f47952u;
        if (num4 != null) {
            bundle.putInt(f47911p1, num4.intValue());
        }
        Integer num5 = this.f47953v;
        if (num5 != null) {
            bundle.putInt(f47913q1, num5.intValue());
        }
        Integer num6 = this.f47954w;
        if (num6 != null) {
            bundle.putInt(f47915r1, num6.intValue());
        }
        Integer num7 = this.f47955x;
        if (num7 != null) {
            bundle.putInt(f47917s1, num7.intValue());
        }
        Integer num8 = this.f47956y;
        if (num8 != null) {
            bundle.putInt(f47919t1, num8.intValue());
        }
        Integer num9 = this.f47957z;
        if (num9 != null) {
            bundle.putInt(f47921u1, num9.intValue());
        }
        Integer num10 = this.E;
        if (num10 != null) {
            bundle.putInt(f47929y1, num10.intValue());
        }
        Integer num11 = this.F;
        if (num11 != null) {
            bundle.putInt(f47931z1, num11.intValue());
        }
        Integer num12 = this.f47944m;
        if (num12 != null) {
            bundle.putInt(C1, num12.intValue());
        }
        Integer num13 = this.J;
        if (num13 != null) {
            bundle.putInt(E1, num13.intValue());
        }
        if (!this.L.isEmpty()) {
            bundle.putStringArrayList(H1, new ArrayList<>(this.L));
        }
        Bundle bundle2 = this.K;
        if (bundle2 != null) {
            bundle.putBundle(I1, bundle2);
        }
        return bundle;
    }

    public int hashCode() {
        return Objects.hash(this.f47932a, this.f47933b, this.f47934c, this.f47935d, this.f47936e, this.f47937f, this.f47938g, this.f47939h, this.f47940i, this.f47941j, Integer.valueOf(Arrays.hashCode(this.f47942k)), this.f47944m, this.f47945n, this.f47946o, this.f47947p, this.f47948q, this.f47949r, this.f47950s, this.f47952u, this.f47953v, this.f47954w, this.f47955x, this.f47956y, this.f47957z, this.A, this.C, this.D, this.E, this.F, this.G, this.H, this.I, this.J, Boolean.valueOf(this.K == null), this.L);
    }

    private f1(b bVar) {
        Boolean boolValueOf = bVar.f47975r;
        Integer numValueOf = bVar.f47974q;
        Integer numValueOf2 = bVar.I;
        if (boolValueOf != null) {
            if (!boolValueOf.booleanValue()) {
                numValueOf = -1;
            } else if (numValueOf == null || numValueOf.intValue() == -1) {
                numValueOf = Integer.valueOf(numValueOf2 != null ? e(numValueOf2.intValue()) : 0);
            }
        } else if (numValueOf != null) {
            boolean z10 = numValueOf.intValue() != -1;
            boolValueOf = Boolean.valueOf(z10);
            if (z10 && numValueOf2 == null) {
                numValueOf2 = Integer.valueOf(f(numValueOf.intValue()));
            }
        }
        this.f47932a = bVar.f47958a;
        this.f47933b = bVar.f47959b;
        this.f47934c = bVar.f47960c;
        this.f47935d = bVar.f47961d;
        this.f47936e = bVar.f47962e;
        this.f47937f = bVar.f47963f;
        this.f47938g = bVar.f47964g;
        this.f47939h = bVar.f47965h;
        this.f47940i = bVar.f47966i;
        this.f47941j = bVar.f47967j;
        this.f47942k = bVar.f47968k;
        this.f47943l = bVar.f47969l;
        this.f47944m = bVar.f47970m;
        this.f47945n = bVar.f47971n;
        this.f47946o = bVar.f47972o;
        this.f47947p = bVar.f47973p;
        this.f47948q = numValueOf;
        this.f47949r = boolValueOf;
        this.f47950s = bVar.f47976s;
        this.f47951t = bVar.f47977t;
        this.f47952u = bVar.f47977t;
        this.f47953v = bVar.f47978u;
        this.f47954w = bVar.f47979v;
        this.f47955x = bVar.f47980w;
        this.f47956y = bVar.f47981x;
        this.f47957z = bVar.f47982y;
        this.A = bVar.f47983z;
        this.B = bVar.A;
        this.C = bVar.B;
        this.D = bVar.C;
        this.E = bVar.D;
        this.F = bVar.E;
        this.G = bVar.F;
        this.H = bVar.G;
        this.I = bVar.H;
        this.J = numValueOf2;
        this.L = bVar.K;
        this.K = bVar.J;
    }
}