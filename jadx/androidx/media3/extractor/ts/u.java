package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.ts.m0;
import androidx.media3.extractor.ts.v;
import com.google.common.collect.k6;

/* JADX INFO: compiled from: MpeghReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class u implements m {
    private static final int A = 2;
    private static final int B = 15;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f57656w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final int f57657x = 1;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final int f57658y = 2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static final int f57659z = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f57660a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a1 f57666g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57669j;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f57671l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57672m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f57674o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f57675p;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private int f57679t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private boolean f57681v;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f57664e = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f57661b = new s0(new byte[15], 2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final r0 f57662c = new r0();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s0 f57663d = new s0();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private v.b f57676q = new v.b();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private int f57677r = -2147483647;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f57678s = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f57680u = -1;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57670k = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57673n = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private double f57667h = -9.223372036854776E18d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private double f57668i = -9.223372036854776E18d;

    public u(String str) {
        this.f57660a = str;
    }

    private void f(s0 s0Var, s0 s0Var2, boolean z10) {
        int iG = s0Var.g();
        int iMin = Math.min(s0Var.a(), s0Var2.a());
        s0Var.w(s0Var2.f(), s0Var2.g(), iMin);
        s0Var2.l0(iMin);
        if (z10) {
            s0Var.j0(iG);
        }
    }

    @xc.m({"output"})
    private void g() {
        int i10;
        if (this.f57681v) {
            this.f57670k = false;
            i10 = 1;
        } else {
            i10 = 0;
        }
        double d10 = (((double) (this.f57678s - this.f57679t)) * 1000000.0d) / ((double) this.f57677r);
        long jRound = Math.round(this.f57667h);
        if (this.f57669j) {
            this.f57669j = false;
            this.f57667h = this.f57668i;
        } else {
            this.f57667h += d10;
        }
        this.f57666g.g(jRound, i10, this.f57675p, 0, null);
        this.f57681v = false;
        this.f57679t = 0;
        this.f57675p = 0;
    }

    @xc.m({"output"})
    private void h(r0 r0Var) throws ParserException {
        v.c cVarH = v.h(r0Var);
        this.f57677r = cVarH.f57708b;
        this.f57678s = cVarH.f57709c;
        long j10 = this.f57680u;
        long j11 = this.f57676q.f57705b;
        if (j10 != j11) {
            this.f57680u = j11;
            int i10 = cVarH.f57707a;
            String strConcat = i10 != -1 ? "mhm1".concat(String.format(".%02X", Integer.valueOf(i10))) : "mhm1";
            byte[] bArr = cVarH.f57710d;
            k6 k6VarM = (bArr == null || bArr.length <= 0) ? null : k6.M(r1.f48988f, bArr);
            m0.b bVar = new m0.b();
            bVar.k0(this.f57665f);
            bVar.X(this.f57660a);
            bVar.A0("audio/mhm1");
            bVar.B0(this.f57677r);
            bVar.V(strConcat);
            bVar.l0(k6VarM);
            this.f57666g.e(bVar.Q());
        }
        this.f57681v = true;
    }

    private boolean i() throws ParserException {
        int iJ = this.f57661b.j();
        this.f57662c.p(this.f57661b.f(), iJ);
        boolean zG = v.g(this.f57662c, this.f57676q);
        if (zG) {
            this.f57674o = 0;
            this.f57675p = this.f57676q.f57706c + iJ + this.f57675p;
        }
        return zG;
    }

    private boolean j(int i10) {
        return i10 == 1 || i10 == 17;
    }

    private boolean k(s0 s0Var) {
        int i10 = this.f57671l;
        if ((i10 & 2) == 0) {
            s0Var.j0(s0Var.j());
            return false;
        }
        if ((i10 & 4) != 0) {
            return true;
        }
        while (s0Var.a() > 0) {
            int i11 = this.f57672m << 8;
            this.f57672m = i11;
            int iU = i11 | s0Var.U();
            this.f57672m = iU;
            if (v.e(iU)) {
                s0Var.j0(s0Var.g() - 3);
                this.f57672m = 0;
                return true;
            }
        }
        return false;
    }

    @xc.m({"output"})
    private void l(s0 s0Var) {
        int iMin = Math.min(s0Var.a(), this.f57676q.f57706c - this.f57674o);
        this.f57666g.b(s0Var, iMin);
        this.f57674o += iMin;
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) throws ParserException {
        this.f57666g.getClass();
        while (s0Var.a() > 0) {
            int i10 = this.f57664e;
            if (i10 != 0) {
                if (i10 == 1) {
                    f(s0Var, this.f57661b, false);
                    if (this.f57661b.a() != 0) {
                        this.f57673n = false;
                    } else if (i()) {
                        this.f57661b.j0(0);
                        a1 a1Var = this.f57666g;
                        s0 s0Var2 = this.f57661b;
                        a1Var.b(s0Var2, s0Var2.j());
                        this.f57661b.f0(2);
                        this.f57663d.f0(this.f57676q.f57706c);
                        this.f57673n = true;
                        this.f57664e = 2;
                    } else if (this.f57661b.j() < 15) {
                        s0 s0Var3 = this.f57661b;
                        s0Var3.i0(s0Var3.j() + 1);
                        this.f57673n = false;
                    }
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException();
                    }
                    if (j(this.f57676q.f57704a)) {
                        f(s0Var, this.f57663d, true);
                    }
                    l(s0Var);
                    int i11 = this.f57674o;
                    v.b bVar = this.f57676q;
                    if (i11 == bVar.f57706c) {
                        int i12 = bVar.f57704a;
                        if (i12 == 1) {
                            byte[] bArrF = this.f57663d.f();
                            h(new r0(bArrF, bArrF.length));
                        } else if (i12 == 17) {
                            byte[] bArrF2 = this.f57663d.f();
                            this.f57679t = v.f(new r0(bArrF2, bArrF2.length));
                        } else if (i12 == 2) {
                            g();
                        }
                        this.f57664e = 1;
                    }
                }
            } else if (k(s0Var)) {
                this.f57664e = 1;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57664e = 0;
        this.f57672m = 0;
        this.f57661b.f0(2);
        this.f57674o = 0;
        this.f57675p = 0;
        this.f57677r = -2147483647;
        this.f57678s = -1;
        this.f57679t = 0;
        this.f57680u = -1L;
        this.f57681v = false;
        this.f57669j = false;
        this.f57673n = true;
        this.f57670k = true;
        this.f57667h = -9.223372036854776E18d;
        this.f57668i = -9.223372036854776E18d;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57665f = eVar.b();
        this.f57666g = uVar.b(eVar.c(), 1);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57671l = i10;
        if (!this.f57670k && (this.f57675p != 0 || !this.f57673n)) {
            this.f57669j = true;
        }
        if (j10 != -9223372036854775807L) {
            if (this.f57669j) {
                this.f57668i = j10;
            } else {
                this.f57667h = j10;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }
}