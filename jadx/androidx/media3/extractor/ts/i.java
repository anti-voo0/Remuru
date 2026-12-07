package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: AdtsReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class i implements m {
    private static final int A = 2;
    private static final int B = 3;
    private static final int C = 4;
    private static final int D = 5;
    private static final int E = 2;
    private static final int F = 8;
    private static final int G = 256;
    private static final int H = 512;
    private static final int I = 768;
    private static final int J = 1024;
    private static final int K = 10;
    private static final int L = 6;
    private static final int N = -1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f57294y = 0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f57295z = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f57296a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r0 f57297b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s0 f57298c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f57299d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f57300e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f57301f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f57302g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private a1 f57303h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a1 f57304i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f57305j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57306k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f57307l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f57308m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57309n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57310o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57311p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f57312q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f57313r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f57314s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f57315t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f57316u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private a1 f57317v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f57318w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f57293x = "AdtsReader";
    private static final byte[] M = {73, 68, 51};

    public i(boolean z10, String str) {
        this(z10, null, 0, str);
    }

    @xc.d({"output", "currentOutput", "id3Output"})
    private void f() {
        this.f57303h.getClass();
        r1.o(this.f57317v);
    }

    private void g(s0 s0Var) {
        if (s0Var.a() == 0) {
            return;
        }
        this.f57297b.f48979a[0] = s0Var.f()[s0Var.g()];
        this.f57297b.q(2);
        int iH = this.f57297b.h(4);
        int i10 = this.f57311p;
        if (i10 != -1 && iH != i10) {
            q();
            return;
        }
        if (!this.f57309n) {
            this.f57309n = true;
            this.f57310o = this.f57312q;
            this.f57311p = iH;
        }
        t();
    }

    private boolean h(s0 s0Var, int i10) {
        s0Var.j0(i10 + 1);
        if (!w(s0Var, this.f57297b.f48979a, 1)) {
            return false;
        }
        this.f57297b.q(4);
        int iH = this.f57297b.h(1);
        int i11 = this.f57310o;
        if (i11 != -1 && iH != i11) {
            return false;
        }
        if (this.f57311p != -1) {
            if (!w(s0Var, this.f57297b.f48979a, 1)) {
                return true;
            }
            this.f57297b.q(2);
            if (this.f57297b.h(4) != this.f57311p) {
                return false;
            }
            s0Var.j0(i10 + 2);
        }
        if (!w(s0Var, this.f57297b.f48979a, 4)) {
            return true;
        }
        this.f57297b.q(14);
        int iH2 = this.f57297b.h(13);
        if (iH2 < 7) {
            return false;
        }
        byte[] bArrF = s0Var.f();
        int iJ = s0Var.j();
        int i12 = i10 + iH2;
        if (i12 >= iJ) {
            return true;
        }
        byte b10 = bArrF[i12];
        if (b10 == -1) {
            int i13 = i12 + 1;
            if (i13 == iJ) {
                return true;
            }
            return l((byte) -1, bArrF[i13]) && ((bArrF[i13] & 8) >> 3) == iH;
        }
        if (b10 != 73) {
            return false;
        }
        int i14 = i12 + 1;
        if (i14 == iJ) {
            return true;
        }
        if (bArrF[i14] != 68) {
            return false;
        }
        int i15 = i12 + 2;
        return i15 == iJ || bArrF[i15] == 51;
    }

    private boolean i(s0 s0Var, byte[] bArr, int i10) {
        int iMin = Math.min(s0Var.a(), i10 - this.f57306k);
        s0Var.w(bArr, this.f57306k, iMin);
        int i11 = this.f57306k + iMin;
        this.f57306k = i11;
        return i11 == i10;
    }

    private void j(s0 s0Var) {
        byte[] bArrF = s0Var.f();
        int iG = s0Var.g();
        int iJ = s0Var.j();
        while (iG < iJ) {
            int i10 = iG + 1;
            byte b10 = bArrF[iG];
            int i11 = b10 & 255;
            if (this.f57307l == 512 && l((byte) -1, (byte) i11) && (this.f57309n || h(s0Var, iG - 1))) {
                this.f57312q = (b10 & 8) >> 3;
                this.f57308m = (b10 & 1) == 0;
                if (this.f57309n) {
                    t();
                } else {
                    r();
                }
                s0Var.j0(i10);
                return;
            }
            int i12 = this.f57307l;
            int i13 = i11 | i12;
            if (i13 == 329) {
                this.f57307l = 768;
            } else if (i13 == 511) {
                this.f57307l = 512;
            } else if (i13 == 836) {
                this.f57307l = 1024;
            } else if (i13 == 1075) {
                u();
                s0Var.j0(i10);
                return;
            } else if (i12 != 256) {
                this.f57307l = 256;
            }
            iG = i10;
        }
        s0Var.j0(iG);
    }

    private boolean l(byte b10, byte b11) {
        return m(((b10 & 255) << 8) | (b11 & 255));
    }

    public static boolean m(int i10) {
        return (i10 & 65526) == 65520;
    }

    @xc.m({"output"})
    private void n() throws ParserException {
        this.f57297b.q(0);
        if (this.f57313r) {
            this.f57297b.s(10);
        } else {
            int i10 = 2;
            int iH = this.f57297b.h(2) + 1;
            if (iH != 2) {
                androidx.media3.common.util.c0.n("AdtsReader", "Detected audio object type: " + iH + ", but assuming AAC LC.");
            } else {
                i10 = iH;
            }
            this.f57297b.s(5);
            byte[] bArrB = androidx.media3.extractor.a.b(i10, this.f57311p, this.f57297b.h(3));
            a.c cVarF = androidx.media3.extractor.a.f(bArrB);
            m0.b bVar = new m0.b();
            bVar.k0(this.f57302g);
            bVar.X(this.f57301f);
            bVar.A0("audio/mp4a-latm");
            bVar.V(cVarF.f55093c);
            bVar.U(cVarF.f55092b);
            bVar.B0(cVarF.f55091a);
            bVar.l0(Collections.singletonList(bArrB));
            bVar.o0(this.f57299d);
            bVar.y0(this.f57300e);
            androidx.media3.common.m0 m0VarQ = bVar.Q();
            this.f57314s = 1024000000 / ((long) m0VarQ.I);
            this.f57303h.e(m0VarQ);
            this.f57313r = true;
        }
        this.f57297b.s(4);
        int iH2 = this.f57297b.h(13);
        int i11 = iH2 - 7;
        if (this.f57308m) {
            i11 = iH2 - 9;
        }
        v(this.f57303h, this.f57314s, 0, i11);
    }

    @xc.m({"id3Output"})
    private void o() {
        this.f57304i.b(this.f57298c, 10);
        this.f57298c.j0(6);
        v(this.f57304i, 0L, 10, this.f57298c.T() + 10);
    }

    @xc.m({"currentOutput"})
    private void p(s0 s0Var) {
        int iMin = Math.min(s0Var.a(), this.f57315t - this.f57306k);
        this.f57317v.b(s0Var, iMin);
        int i10 = this.f57306k + iMin;
        this.f57306k = i10;
        if (i10 == this.f57315t) {
            com.google.common.base.j0.g0(this.f57316u != -9223372036854775807L);
            this.f57317v.g(this.f57316u, 1, this.f57315t, 0, null);
            this.f57316u += this.f57318w;
            s();
        }
    }

    private void q() {
        this.f57309n = false;
        s();
    }

    private void r() {
        this.f57305j = 1;
        this.f57306k = 0;
    }

    private void s() {
        this.f57305j = 0;
        this.f57306k = 0;
        this.f57307l = 256;
    }

    private void t() {
        this.f57305j = 3;
        this.f57306k = 0;
    }

    private void u() {
        this.f57305j = 2;
        this.f57306k = M.length;
        this.f57315t = 0;
        this.f57298c.j0(0);
    }

    private void v(a1 a1Var, long j10, int i10, int i11) {
        this.f57305j = 4;
        this.f57306k = i10;
        this.f57317v = a1Var;
        this.f57318w = j10;
        this.f57315t = i11;
    }

    private boolean w(s0 s0Var, byte[] bArr, int i10) {
        if (s0Var.a() < i10) {
            return false;
        }
        s0Var.w(bArr, 0, i10);
        return true;
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) throws ParserException {
        f();
        while (s0Var.a() > 0) {
            int i10 = this.f57305j;
            if (i10 == 0) {
                j(s0Var);
            } else if (i10 == 1) {
                g(s0Var);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i(s0Var, this.f57297b.f48979a, this.f57308m ? 7 : 5)) {
                        n();
                    }
                } else {
                    if (i10 != 4) {
                        throw new IllegalStateException();
                    }
                    p(s0Var);
                }
            } else if (i(s0Var, this.f57298c.f(), 10)) {
                o();
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57316u = -9223372036854775807L;
        q();
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57302g = eVar.b();
        a1 a1VarB = uVar.b(eVar.c(), 1);
        this.f57303h = a1VarB;
        this.f57317v = a1VarB;
        if (!this.f57296a) {
            this.f57304i = new androidx.media3.extractor.o();
            return;
        }
        eVar.a();
        a1 a1VarB2 = uVar.b(eVar.c(), 5);
        this.f57304i = a1VarB2;
        m0.b bVar = new m0.b();
        bVar.k0(eVar.b());
        bVar.X(this.f57301f);
        bVar.A0("application/id3");
        a1VarB2.e(bVar.Q());
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57316u = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }

    public long k() {
        return this.f57314s;
    }

    public i(boolean z10, @androidx.annotation.q0 String str, int i10, String str2) {
        this.f57297b = new r0(new byte[7], 7);
        this.f57298c = new s0(Arrays.copyOf(M, 10));
        this.f57310o = -1;
        this.f57311p = -1;
        this.f57314s = -9223372036854775807L;
        this.f57316u = -9223372036854775807L;
        this.f57296a = z10;
        this.f57299d = str;
        this.f57300e = i10;
        this.f57301f = str2;
        s();
    }
}