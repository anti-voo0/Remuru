package androidx.media3.exoplayer.analytics;

import androidx.media3.exoplayer.analytics.b;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: PlaybackStats.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.media3.common.util.h1
public final class h4 {
    public static final int O = 0;
    public static final int P = 1;
    public static final int Q = 2;
    public static final int R = 3;
    public static final int S = 4;
    public static final int T = 5;
    public static final int U = 6;
    public static final int V = 7;
    public static final int W = 9;
    public static final int X = 10;
    public static final int Y = 11;
    public static final int Z = 12;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final int f50490a0 = 13;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final int f50491b0 = 14;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final int f50492c0 = 15;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    static final int f50493d0 = 16;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final h4 f50494e0 = W(new h4[0]);
    public final int A;
    public final long B;
    public final int C;
    public final long D;
    public final long E;
    public final long F;
    public final long G;
    public final long H;
    public final int I;
    public final int J;
    public final int K;
    public final List<a> L;
    public final List<a> M;
    private final long[] N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f50495a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<c> f50496b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<long[]> f50497c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f50498d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f50499e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f50500f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f50501g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f50502h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f50503i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f50504j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f50505k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f50506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final int f50507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f50508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f50509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f50510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final List<b> f50511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final List<b> f50512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final long f50513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f50514t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final long f50515u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final long f50516v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final long f50517w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final long f50518x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f50519y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final int f50520z;

    /* JADX INFO: compiled from: PlaybackStats.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b.C0437b f50521a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Exception f50522b;

        public a(b.C0437b c0437b, Exception exc) {
            this.f50521a = c0437b;
            this.f50522b = exc;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f50521a.equals(aVar.f50521a)) {
                return this.f50522b.equals(aVar.f50522b);
            }
            return false;
        }

        public int hashCode() {
            return this.f50522b.hashCode() + (this.f50521a.hashCode() * 31);
        }
    }

    /* JADX INFO: compiled from: PlaybackStats.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b.C0437b f50523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @androidx.annotation.q0
        public final androidx.media3.common.m0 f50524b;

        public b(b.C0437b c0437b, @androidx.annotation.q0 androidx.media3.common.m0 m0Var) {
            this.f50523a = c0437b;
            this.f50524b = m0Var;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && b.class == obj.getClass()) {
                b bVar = (b) obj;
                if (!this.f50523a.equals(bVar.f50523a)) {
                    return false;
                }
                androidx.media3.common.m0 m0Var = this.f50524b;
                androidx.media3.common.m0 m0Var2 = bVar.f50524b;
                if (m0Var != null) {
                    return m0Var.equals(m0Var2);
                }
                if (m0Var2 == null) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int iHashCode = this.f50523a.hashCode() * 31;
            androidx.media3.common.m0 m0Var = this.f50524b;
            return iHashCode + (m0Var != null ? m0Var.hashCode() : 0);
        }
    }

    /* JADX INFO: compiled from: PlaybackStats.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final b.C0437b f50525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f50526b;

        public c(b.C0437b c0437b, int i10) {
            this.f50525a = c0437b;
            this.f50526b = i10;
        }

        public boolean equals(@androidx.annotation.q0 Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || c.class != obj.getClass()) {
                return false;
            }
            c cVar = (c) obj;
            if (this.f50526b != cVar.f50526b) {
                return false;
            }
            return this.f50525a.equals(cVar.f50525a);
        }

        public int hashCode() {
            return (this.f50525a.hashCode() * 31) + this.f50526b;
        }
    }

    h4(int i10, long[] jArr, List<c> list, List<long[]> list2, long j10, int i11, int i12, int i13, int i14, long j11, int i15, int i16, int i17, int i18, int i19, long j12, int i20, List<b> list3, List<b> list4, long j13, long j14, long j15, long j16, long j17, long j18, int i21, int i22, int i23, long j19, int i24, long j20, long j21, long j22, long j23, long j24, int i25, int i26, int i27, List<a> list5, List<a> list6) {
        this.f50495a = i10;
        this.N = jArr;
        this.f50496b = Collections.unmodifiableList(list);
        this.f50497c = Collections.unmodifiableList(list2);
        this.f50498d = j10;
        this.f50499e = i11;
        this.f50500f = i12;
        this.f50501g = i13;
        this.f50502h = i14;
        this.f50503i = j11;
        this.f50504j = i15;
        this.f50505k = i16;
        this.f50506l = i17;
        this.f50507m = i18;
        this.f50508n = i19;
        this.f50509o = j12;
        this.f50510p = i20;
        this.f50511q = Collections.unmodifiableList(list3);
        this.f50512r = Collections.unmodifiableList(list4);
        this.f50513s = j13;
        this.f50514t = j14;
        this.f50515u = j15;
        this.f50516v = j16;
        this.f50517w = j17;
        this.f50518x = j18;
        this.f50519y = i21;
        this.f50520z = i22;
        this.A = i23;
        this.B = j19;
        this.C = i24;
        this.D = j20;
        this.E = j21;
        this.F = j22;
        this.G = j23;
        this.H = j24;
        this.I = i25;
        this.J = i26;
        this.K = i27;
        this.L = Collections.unmodifiableList(list5);
        this.M = Collections.unmodifiableList(list6);
    }

    public static h4 W(h4... h4VarArr) {
        h4[] h4VarArr2 = h4VarArr;
        int i10 = 16;
        long[] jArr = new long[16];
        int length = h4VarArr2.length;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int i25 = 0;
        long j10 = 0;
        long j11 = 0;
        long j12 = 0;
        long j13 = 0;
        long j14 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        long j19 = 0;
        long j20 = -1;
        long j21 = -1;
        long j22 = -1;
        long jMax = -9223372036854775807L;
        int i26 = -1;
        long jMin = -9223372036854775807L;
        long j23 = -9223372036854775807L;
        int i27 = 0;
        int i28 = 0;
        int i29 = 0;
        while (i27 < length) {
            long j24 = j20;
            h4 h4Var = h4VarArr2[i27];
            i11 += h4Var.f50495a;
            int i30 = 0;
            while (i30 < i10) {
                jArr[i30] = jArr[i30] + h4Var.N[i30];
                i30++;
                i10 = 16;
            }
            if (jMin == -9223372036854775807L) {
                jMin = h4Var.f50498d;
            } else {
                long j25 = h4Var.f50498d;
                if (j25 != -9223372036854775807L) {
                    jMin = Math.min(jMin, j25);
                }
            }
            i12 += h4Var.f50499e;
            i28 += h4Var.f50500f;
            i29 += h4Var.f50501g;
            i13 += h4Var.f50502h;
            if (j23 == -9223372036854775807L) {
                j23 = h4Var.f50503i;
            } else {
                long j26 = h4Var.f50503i;
                if (j26 != -9223372036854775807L) {
                    j23 += j26;
                }
            }
            i14 += h4Var.f50504j;
            i15 += h4Var.f50505k;
            i16 += h4Var.f50506l;
            i17 += h4Var.f50507m;
            i18 += h4Var.f50508n;
            if (jMax == -9223372036854775807L) {
                jMax = h4Var.f50509o;
            } else {
                long j27 = h4Var.f50509o;
                if (j27 != -9223372036854775807L) {
                    jMax = Math.max(jMax, j27);
                }
            }
            i19 += h4Var.f50510p;
            j10 += h4Var.f50513s;
            j11 += h4Var.f50514t;
            j12 += h4Var.f50515u;
            j13 += h4Var.f50516v;
            j14 += h4Var.f50517w;
            j15 += h4Var.f50518x;
            i20 += h4Var.f50519y;
            i21 += h4Var.f50520z;
            if (i26 == -1) {
                i26 = h4Var.A;
            } else {
                int i31 = h4Var.A;
                if (i31 != -1) {
                    i26 += i31;
                }
            }
            if (j21 == j24) {
                j21 = h4Var.B;
            } else {
                long j28 = h4Var.B;
                if (j28 != j24) {
                    j21 += j28;
                }
            }
            i22 += h4Var.C;
            if (j22 == j24) {
                j22 = h4Var.D;
            } else {
                long j29 = h4Var.D;
                if (j29 != j24) {
                    j22 += j29;
                }
            }
            j16 += h4Var.E;
            j17 += h4Var.F;
            j18 += h4Var.G;
            j19 += h4Var.H;
            i23 += h4Var.I;
            i24 += h4Var.J;
            i25 += h4Var.K;
            i27++;
            h4VarArr2 = h4VarArr;
            j20 = j24;
            i10 = 16;
        }
        long j30 = jMax;
        List list = Collections.EMPTY_LIST;
        return new h4(i11, jArr, list, list, jMin, i12, i28, i29, i13, j23, i14, i15, i16, i17, i18, j30, i19, list, list, j10, j11, j12, j13, j14, j15, i20, i21, i26, j21, i22, j22, j16, j17, j18, j19, i23, i24, i25, list, list);
    }

    public float A() {
        return 1.0f / e();
    }

    public float B() {
        return 1.0f / H();
    }

    public float C() {
        return 1.0f / K();
    }

    public int D() {
        long j10 = this.f50515u;
        if (j10 == 0) {
            return -1;
        }
        return (int) (this.f50516v / j10);
    }

    public int E() {
        long j10 = this.f50513s;
        if (j10 == 0) {
            return -1;
        }
        return (int) (this.f50514t / j10);
    }

    public long F() {
        if (this.f50499e == 0) {
            return -9223372036854775807L;
        }
        return U() / ((long) this.f50499e);
    }

    public long G(long j10) {
        if (this.f50497c.isEmpty()) {
            return -9223372036854775807L;
        }
        int i10 = 0;
        while (i10 < this.f50497c.size() && this.f50497c.get(i10)[0] <= j10) {
            i10++;
        }
        if (i10 == 0) {
            return this.f50497c.get(0)[1];
        }
        if (i10 == this.f50497c.size()) {
            return ((long[]) androidx.appcompat.view.menu.d.a(this.f50497c, 1))[1];
        }
        int i11 = i10 - 1;
        long j11 = this.f50497c.get(i11)[0];
        long j12 = this.f50497c.get(i11)[1];
        long j13 = this.f50497c.get(i10)[0];
        long j14 = this.f50497c.get(i10)[1];
        long j15 = j13 - j11;
        if (j15 == 0) {
            return j12;
        }
        return j12 + ((long) ((j14 - j12) * ((j10 - j11) / j15)));
    }

    public float H() {
        long j10 = this.N[3];
        if (j10 == 0) {
            return 0.0f;
        }
        return (this.K * 1000.0f) / j10;
    }

    public int I(long j10) {
        int i10 = 0;
        for (c cVar : this.f50496b) {
            if (cVar.f50525a.f50408a > j10) {
                break;
            }
            i10 = cVar.f50526b;
        }
        return i10;
    }

    public long J(int i10) {
        return this.N[i10];
    }

    public float K() {
        long j10 = this.N[3];
        if (j10 == 0) {
            return 0.0f;
        }
        return (this.f50508n * 1000.0f) / j10;
    }

    public float L() {
        long jQ = Q();
        if (jQ == 0) {
            return 0.0f;
        }
        return S() / jQ;
    }

    public float M() {
        long jQ = Q();
        if (jQ == 0) {
            return 0.0f;
        }
        return this.N[5] / jQ;
    }

    public long N() {
        long j10 = 0;
        for (int i10 = 0; i10 < 16; i10++) {
            j10 += this.N[i10];
        }
        return j10;
    }

    public long O() {
        return this.N[2];
    }

    public long P() {
        long[] jArr = this.N;
        return jArr[4] + jArr[7];
    }

    public long Q() {
        return U() + this.N[3];
    }

    public long R() {
        return this.N[3];
    }

    public long S() {
        return this.N[6];
    }

    public long T() {
        return this.N[5];
    }

    public long U() {
        long[] jArr = this.N;
        return jArr[2] + jArr[6] + jArr[5];
    }

    public float V() {
        long jQ = Q();
        if (jQ == 0) {
            return 0.0f;
        }
        return U() / jQ;
    }

    public float a() {
        int i10 = this.f50500f;
        int i11 = this.f50495a;
        int i12 = this.f50499e;
        int i13 = i10 - (i11 - i12);
        if (i12 == 0) {
            return 0.0f;
        }
        return i13 / i12;
    }

    public float b() {
        long j10 = this.N[3];
        if (j10 == 0) {
            return 0.0f;
        }
        return (this.H * 1000.0f) / j10;
    }

    public float c() {
        long j10 = this.N[3];
        if (j10 == 0) {
            return 0.0f;
        }
        return (this.G * 1000.0f) / j10;
    }

    public float d() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f50501g / i10;
    }

    public float e() {
        long j10 = this.N[3];
        if (j10 == 0) {
            return 0.0f;
        }
        return (this.J * 1000.0f) / j10;
    }

    public float f() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.I / i10;
    }

    public float g() {
        long jQ = Q();
        if (jQ == 0) {
            return 0.0f;
        }
        return this.N[2] / jQ;
    }

    public int h() {
        long j10 = this.f50517w;
        if (j10 == 0) {
            return -1;
        }
        return (int) (this.f50518x / j10);
    }

    public int i() {
        long j10 = this.E;
        if (j10 == 0) {
            return -1;
        }
        return (int) ((this.F * 8000) / j10);
    }

    public long j() {
        if (this.f50495a == 0) {
            return -9223372036854775807L;
        }
        return N() / ((long) this.f50495a);
    }

    public int k() {
        int i10 = this.C;
        if (i10 == 0) {
            return -1;
        }
        return (int) (this.D / ((long) i10));
    }

    public int l() {
        int i10 = this.f50520z;
        if (i10 == 0) {
            return -1;
        }
        return (int) (this.B / ((long) i10));
    }

    public int m() {
        int i10 = this.f50519y;
        if (i10 == 0) {
            return -1;
        }
        return this.A / i10;
    }

    public long n() {
        int i10 = this.f50504j;
        if (i10 == 0) {
            return -9223372036854775807L;
        }
        return this.f50503i / ((long) i10);
    }

    public float o() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.K / i10;
    }

    public float p() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f50506l / i10;
    }

    public float q() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f50505k / i10;
    }

    public long r() {
        if (this.f50499e == 0) {
            return -9223372036854775807L;
        }
        return P() / ((long) this.f50499e);
    }

    public long s() {
        if (this.f50499e == 0) {
            return -9223372036854775807L;
        }
        return Q() / ((long) this.f50499e);
    }

    public long t() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return -9223372036854775807L;
        }
        return this.N[3] / ((long) i10);
    }

    public float u() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f50508n / i10;
    }

    public long v() {
        if (this.f50499e == 0) {
            return -9223372036854775807L;
        }
        return S() / ((long) this.f50499e);
    }

    public float w() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return 0.0f;
        }
        return this.f50507m / i10;
    }

    public long x() {
        int i10 = this.f50499e;
        if (i10 == 0) {
            return -9223372036854775807L;
        }
        return this.N[5] / ((long) i10);
    }

    public long y() {
        int i10 = this.f50508n;
        if (i10 == 0) {
            return -9223372036854775807L;
        }
        long[] jArr = this.N;
        return (jArr[6] + jArr[7]) / ((long) i10);
    }

    public long z() {
        int i10 = this.f50507m;
        if (i10 == 0) {
            return -9223372036854775807L;
        }
        return this.N[5] / ((long) i10);
    }
}