package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import java.util.Collections;

/* JADX INFO: compiled from: LatmReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class s implements m {
    private static final int A = 3;
    private static final int B = 1024;
    private static final int C = 86;
    private static final int D = 224;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f57612x = 0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f57613y = 1;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f57614z = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f57615a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57616b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f57617c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f57618d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r0 f57619e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a1 f57620f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f57621g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private androidx.media3.common.m0 f57622h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57623i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f57624j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f57625k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f57626l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f57627m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57628n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57629o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57630p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f57631q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f57632r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f57633s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f57634t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f57635u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f57636v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @androidx.annotation.q0
    private String f57637w;

    public s(@androidx.annotation.q0 String str, int i10, String str2) {
        this.f57615a = str;
        this.f57616b = i10;
        this.f57617c = str2;
        s0 s0Var = new s0(1024);
        this.f57618d = s0Var;
        byte[] bArrF = s0Var.f();
        this.f57619e = new r0(bArrF, bArrF.length);
        this.f57627m = -9223372036854775807L;
    }

    private static long f(r0 r0Var) {
        return r0Var.h((r0Var.h(2) + 1) * 8);
    }

    @xc.m({"output"})
    private void g(r0 r0Var) throws ParserException {
        if (!r0Var.g()) {
            this.f57628n = true;
            l(r0Var);
        } else if (!this.f57628n) {
            return;
        }
        if (this.f57629o != 0) {
            throw ParserException.a(null, null);
        }
        if (this.f57630p != 0) {
            throw ParserException.a(null, null);
        }
        k(r0Var, j(r0Var));
        if (this.f57632r) {
            r0Var.s((int) this.f57633s);
        }
    }

    private int h(r0 r0Var) throws ParserException {
        int iB = r0Var.b();
        a.c cVarE = androidx.media3.extractor.a.e(r0Var, true);
        this.f57637w = cVarE.f55093c;
        this.f57634t = cVarE.f55091a;
        this.f57636v = cVarE.f55092b;
        return iB - r0Var.b();
    }

    private void i(r0 r0Var) {
        int iH = r0Var.h(3);
        this.f57631q = iH;
        if (iH == 0) {
            r0Var.s(8);
            return;
        }
        if (iH == 1) {
            r0Var.s(9);
            return;
        }
        if (iH == 3 || iH == 4 || iH == 5) {
            r0Var.s(6);
        } else {
            if (iH != 6 && iH != 7) {
                throw new IllegalStateException();
            }
            r0Var.s(1);
        }
    }

    private int j(r0 r0Var) throws ParserException {
        int iH;
        if (this.f57631q != 0) {
            throw ParserException.a(null, null);
        }
        int i10 = 0;
        do {
            iH = r0Var.h(8);
            i10 += iH;
        } while (iH == 255);
        return i10;
    }

    @xc.m({"output"})
    private void k(r0 r0Var, int i10) {
        int iE = r0Var.e();
        if ((iE & 7) == 0) {
            this.f57618d.j0(iE >> 3);
        } else {
            r0Var.i(this.f57618d.f(), 0, i10 * 8);
            this.f57618d.j0(0);
        }
        this.f57620f.b(this.f57618d, i10);
        com.google.common.base.j0.g0(this.f57627m != -9223372036854775807L);
        this.f57620f.g(this.f57627m, 1, i10, 0, null);
        this.f57627m += this.f57635u;
    }

    @xc.m({"output"})
    private void l(r0 r0Var) throws ParserException {
        boolean zG;
        int iH = r0Var.h(1);
        int iH2 = iH == 1 ? r0Var.h(1) : 0;
        this.f57629o = iH2;
        if (iH2 != 0) {
            throw ParserException.a(null, null);
        }
        if (iH == 1) {
            f(r0Var);
        }
        if (!r0Var.g()) {
            throw ParserException.a(null, null);
        }
        this.f57630p = r0Var.h(6);
        int iH3 = r0Var.h(4);
        int iH4 = r0Var.h(3);
        if (iH3 != 0 || iH4 != 0) {
            throw ParserException.a(null, null);
        }
        if (iH == 0) {
            int iE = r0Var.e();
            int iH5 = h(r0Var);
            r0Var.q(iE);
            byte[] bArr = new byte[(iH5 + 7) / 8];
            r0Var.i(bArr, 0, iH5);
            m0.b bVar = new m0.b();
            bVar.k0(this.f57621g);
            bVar.X(this.f57617c);
            bVar.A0("audio/mp4a-latm");
            bVar.V(this.f57637w);
            bVar.U(this.f57636v);
            bVar.B0(this.f57634t);
            bVar.l0(Collections.singletonList(bArr));
            bVar.o0(this.f57615a);
            bVar.y0(this.f57616b);
            androidx.media3.common.m0 m0VarQ = bVar.Q();
            if (!m0VarQ.equals(this.f57622h)) {
                this.f57622h = m0VarQ;
                this.f57635u = 1024000000 / ((long) m0VarQ.I);
                this.f57620f.e(m0VarQ);
            }
        } else {
            r0Var.s(((int) f(r0Var)) - h(r0Var));
        }
        i(r0Var);
        boolean zG2 = r0Var.g();
        this.f57632r = zG2;
        this.f57633s = 0L;
        if (zG2) {
            if (iH == 1) {
                this.f57633s = f(r0Var);
            } else {
                do {
                    zG = r0Var.g();
                    this.f57633s = (this.f57633s << 8) + ((long) r0Var.h(8));
                } while (zG);
            }
        }
        if (r0Var.g()) {
            r0Var.s(8);
        }
    }

    private void m(int i10) {
        this.f57618d.f0(i10);
        r0 r0Var = this.f57619e;
        byte[] bArrF = this.f57618d.f();
        r0Var.getClass();
        r0Var.p(bArrF, bArrF.length);
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) throws ParserException {
        this.f57620f.getClass();
        while (s0Var.a() > 0) {
            int i10 = this.f57623i;
            if (i10 != 0) {
                if (i10 == 1) {
                    int iU = s0Var.U();
                    if ((iU & 224) == 224) {
                        this.f57626l = iU;
                        this.f57623i = 2;
                    } else if (iU != 86) {
                        this.f57623i = 0;
                    }
                } else if (i10 == 2) {
                    int iU2 = ((this.f57626l & (-225)) << 8) | s0Var.U();
                    this.f57625k = iU2;
                    if (iU2 > this.f57618d.f().length) {
                        m(this.f57625k);
                    }
                    this.f57624j = 0;
                    this.f57623i = 3;
                } else {
                    if (i10 != 3) {
                        throw new IllegalStateException();
                    }
                    int iMin = Math.min(s0Var.a(), this.f57625k - this.f57624j);
                    s0Var.w(this.f57619e.f48979a, this.f57624j, iMin);
                    int i11 = this.f57624j + iMin;
                    this.f57624j = i11;
                    if (i11 == this.f57625k) {
                        this.f57619e.q(0);
                        g(this.f57619e);
                        this.f57623i = 0;
                    }
                }
            } else if (s0Var.U() == 86) {
                this.f57623i = 1;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57623i = 0;
        this.f57627m = -9223372036854775807L;
        this.f57628n = false;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57620f = uVar.b(eVar.c(), 1);
        this.f57621g = eVar.b();
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57627m = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }
}