package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.p;
import androidx.media3.extractor.ts.m0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DtsReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class k implements m {
    static final int A = 5408;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57340r = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f57341s = 1;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f57342t = 2;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f57343u = 3;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f57344v = 4;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f57345w = 5;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f57346x = 6;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f57347y = 18;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    static final int f57348z = 4096;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f57349a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f57351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f57353e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57354f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a1 f57355g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57357i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f57358j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f57359k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.media3.common.m0 f57360l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57361m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f57362n;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57356h = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f57365q = -9223372036854775807L;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicInteger f57350b = new AtomicInteger();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57363o = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57364p = -1;

    public k(@androidx.annotation.q0 String str, int i10, int i11, String str2) {
        this.f57349a = new s0(new byte[i11]);
        this.f57351c = str;
        this.f57352d = i10;
        this.f57353e = str2;
    }

    private boolean f(s0 s0Var, byte[] bArr, int i10) {
        int iMin = Math.min(s0Var.a(), i10 - this.f57357i);
        s0Var.w(bArr, this.f57357i, iMin);
        int i11 = this.f57357i + iMin;
        this.f57357i = i11;
        return i11 == i10;
    }

    @xc.m({"output"})
    private void g() {
        byte[] bArrF = this.f57349a.f();
        if (this.f57360l == null) {
            androidx.media3.common.m0 m0VarI = androidx.media3.extractor.p.i(bArrF, this.f57354f, this.f57351c, this.f57352d, this.f57353e, null);
            this.f57360l = m0VarI;
            this.f57355g.e(m0VarI);
        }
        this.f57361m = androidx.media3.extractor.p.b(bArrF);
        this.f57359k = com.google.common.primitives.l.e(r1.k2(androidx.media3.extractor.p.h(bArrF), this.f57360l.I));
    }

    @xc.m({"output"})
    private void h() throws ParserException {
        p.c cVarJ = androidx.media3.extractor.p.j(this.f57349a.f());
        k(cVarJ);
        this.f57361m = cVarJ.f56475d;
        long j10 = cVarJ.f56476e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f57359k = j10;
    }

    @xc.m({"output"})
    private void i() throws ParserException {
        p.c cVarL = androidx.media3.extractor.p.l(this.f57349a.f(), this.f57350b);
        if (this.f57362n == 3) {
            k(cVarL);
        }
        this.f57361m = cVarL.f56475d;
        long j10 = cVarL.f56476e;
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        this.f57359k = j10;
    }

    private boolean j(s0 s0Var) {
        while (s0Var.a() > 0) {
            int i10 = this.f57358j << 8;
            this.f57358j = i10;
            int iU = i10 | s0Var.U();
            this.f57358j = iU;
            int iC = androidx.media3.extractor.p.c(iU);
            this.f57362n = iC;
            if (iC != 0) {
                byte[] bArrF = this.f57349a.f();
                int i11 = this.f57358j;
                bArrF[0] = (byte) ((i11 >> 24) & 255);
                bArrF[1] = (byte) ((i11 >> 16) & 255);
                bArrF[2] = (byte) ((i11 >> 8) & 255);
                bArrF[3] = (byte) (i11 & 255);
                this.f57357i = 4;
                this.f57358j = 0;
                return true;
            }
        }
        return false;
    }

    @xc.m({"output"})
    private void k(p.c cVar) {
        int i10;
        int i11 = cVar.f56473b;
        if (i11 == -2147483647 || (i10 = cVar.f56474c) == -1) {
            return;
        }
        androidx.media3.common.m0 m0Var = this.f57360l;
        if (m0Var != null && i10 == m0Var.H && i11 == m0Var.I && Objects.equals(cVar.f56472a, m0Var.f48328p)) {
            return;
        }
        androidx.media3.common.m0 m0Var2 = this.f57360l;
        m0.b bVar = m0Var2 == null ? new m0.b() : m0Var2.b();
        bVar.k0(this.f57354f);
        bVar.X(this.f57353e);
        bVar.A0(cVar.f56472a);
        bVar.U(cVar.f56474c);
        bVar.B0(cVar.f56473b);
        bVar.o0(this.f57351c);
        bVar.y0(this.f57352d);
        androidx.media3.common.m0 m0VarQ = bVar.Q();
        this.f57360l = m0VarQ;
        this.f57355g.e(m0VarQ);
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) throws ParserException {
        this.f57355g.getClass();
        while (s0Var.a() > 0) {
            switch (this.f57356h) {
                case 0:
                    if (j(s0Var)) {
                        int i10 = this.f57362n;
                        if (i10 == 3 || i10 == 4) {
                            this.f57356h = 4;
                        } else if (i10 != 1) {
                            this.f57356h = 2;
                        } else {
                            this.f57356h = 1;
                        }
                    }
                    break;
                case 1:
                    if (f(s0Var, this.f57349a.f(), 18)) {
                        g();
                        this.f57349a.j0(0);
                        this.f57355g.b(this.f57349a, 18);
                        this.f57356h = 6;
                    }
                    break;
                case 2:
                    if (f(s0Var, this.f57349a.f(), 7)) {
                        this.f57363o = androidx.media3.extractor.p.k(this.f57349a.f());
                        this.f57356h = 3;
                    }
                    break;
                case 3:
                    if (f(s0Var, this.f57349a.f(), this.f57363o)) {
                        h();
                        this.f57349a.j0(0);
                        this.f57355g.b(this.f57349a, this.f57363o);
                        this.f57356h = 6;
                    }
                    break;
                case 4:
                    if (f(s0Var, this.f57349a.f(), 6)) {
                        int iM = androidx.media3.extractor.p.m(this.f57349a.f());
                        this.f57364p = iM;
                        int i11 = this.f57357i;
                        if (i11 > iM) {
                            int i12 = i11 - iM;
                            this.f57357i = i11 - i12;
                            s0Var.j0(s0Var.g() - i12);
                        }
                        this.f57356h = 5;
                    }
                    break;
                case 5:
                    if (f(s0Var, this.f57349a.f(), this.f57364p)) {
                        i();
                        this.f57349a.j0(0);
                        this.f57355g.b(this.f57349a, this.f57364p);
                        this.f57356h = 6;
                    }
                    break;
                case 6:
                    int iMin = Math.min(s0Var.a(), this.f57361m - this.f57357i);
                    this.f57355g.b(s0Var, iMin);
                    int i13 = this.f57357i + iMin;
                    this.f57357i = i13;
                    if (i13 == this.f57361m) {
                        com.google.common.base.j0.g0(this.f57365q != -9223372036854775807L);
                        this.f57355g.g(this.f57365q, this.f57362n == 4 ? 0 : 1, this.f57361m, 0, null);
                        this.f57365q += this.f57359k;
                        this.f57356h = 0;
                    }
                    break;
                default:
                    throw new IllegalStateException();
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57356h = 0;
        this.f57357i = 0;
        this.f57358j = 0;
        this.f57365q = -9223372036854775807L;
        this.f57350b.set(0);
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57354f = eVar.b();
        this.f57355g = uVar.b(eVar.c(), 1);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57365q = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }
}