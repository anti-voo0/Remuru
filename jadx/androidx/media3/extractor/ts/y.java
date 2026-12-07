package androidx.media3.extractor.ts;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.ts.m0;

/* JADX INFO: compiled from: PesReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class y implements m0 {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f57719p = "PesReader";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f57720q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57721r = 1;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f57722s = 2;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int f57723t = 3;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final int f57724u = 9;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final int f57725v = 10;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final int f57726w = 10;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final m f57727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final r0 f57728e = new r0(new byte[10], 10);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57729f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57730g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private c1 f57731h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f57732i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57733j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57734k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f57735l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57736m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f57737n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f57738o;

    public y(m mVar) {
        this.f57727d = mVar;
    }

    private boolean e(s0 s0Var, @androidx.annotation.q0 byte[] bArr, int i10) {
        int iMin = Math.min(s0Var.a(), i10 - this.f57730g);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            s0Var.l0(iMin);
        } else {
            s0Var.w(bArr, this.f57730g, iMin);
        }
        int i11 = this.f57730g + iMin;
        this.f57730g = i11;
        return i11 == i10;
    }

    private boolean f() {
        this.f57728e.q(0);
        int iH = this.f57728e.h(24);
        if (iH != 1) {
            androidx.media3.common.audio.g.a("Unexpected start code prefix: ", iH, "PesReader");
            this.f57736m = -1;
            return false;
        }
        this.f57728e.s(8);
        int iH2 = this.f57728e.h(16);
        this.f57728e.s(5);
        this.f57737n = this.f57728e.g();
        this.f57728e.s(2);
        this.f57732i = this.f57728e.g();
        this.f57733j = this.f57728e.g();
        this.f57728e.s(6);
        int iH3 = this.f57728e.h(8);
        this.f57735l = iH3;
        if (iH2 == 0) {
            this.f57736m = -1;
        } else {
            int i10 = (iH2 - 3) - iH3;
            this.f57736m = i10;
            if (i10 < 0) {
                androidx.media3.common.util.c0.n("PesReader", "Found negative packet payload size: " + this.f57736m);
                this.f57736m = -1;
            }
        }
        return true;
    }

    @xc.m({"timestampAdjuster"})
    private void g() {
        this.f57728e.q(0);
        this.f57738o = -9223372036854775807L;
        if (this.f57732i) {
            this.f57728e.s(4);
            long jH = ((long) this.f57728e.h(3)) << 30;
            this.f57728e.s(1);
            long jH2 = jH | ((long) (this.f57728e.h(15) << 15));
            this.f57728e.s(1);
            long jH3 = jH2 | ((long) this.f57728e.h(15));
            this.f57728e.s(1);
            if (!this.f57734k && this.f57733j) {
                this.f57728e.s(4);
                long jH4 = ((long) this.f57728e.h(3)) << 30;
                this.f57728e.s(1);
                long jH5 = jH4 | ((long) (this.f57728e.h(15) << 15));
                this.f57728e.s(1);
                long jH6 = jH5 | ((long) this.f57728e.h(15));
                this.f57728e.s(1);
                this.f57731h.b(jH6);
                this.f57734k = true;
            }
            this.f57738o = this.f57731h.b(jH3);
        }
    }

    private void h(int i10) {
        this.f57729f = i10;
        this.f57730g = 0;
    }

    @Override // androidx.media3.extractor.ts.m0
    public void a(s0 s0Var, int i10) throws ParserException {
        this.f57731h.getClass();
        if ((i10 & 1) != 0) {
            int i11 = this.f57729f;
            if (i11 != 0 && i11 != 1) {
                if (i11 == 2) {
                    androidx.media3.common.util.c0.n("PesReader", "Unexpected start indicator reading extended header");
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException();
                    }
                    if (this.f57736m != -1) {
                        androidx.media3.common.util.c0.n("PesReader", "Unexpected start indicator: expected " + this.f57736m + " more bytes");
                    }
                    this.f57727d.e(s0Var.j() == 0);
                }
            }
            h(1);
        }
        while (s0Var.a() > 0) {
            int i12 = this.f57729f;
            if (i12 == 0) {
                s0Var.l0(s0Var.a());
            } else if (i12 != 1) {
                if (i12 == 2) {
                    if (e(s0Var, this.f57728e.f48979a, Math.min(10, this.f57735l)) && e(s0Var, null, this.f57735l)) {
                        g();
                        i10 |= this.f57737n ? 4 : 0;
                        this.f57727d.d(this.f57738o, i10);
                        h(3);
                    }
                } else {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                    int iA = s0Var.a();
                    int i13 = this.f57736m;
                    int i14 = i13 == -1 ? 0 : iA - i13;
                    if (i14 > 0) {
                        iA -= i14;
                        s0Var.i0(s0Var.g() + iA);
                    }
                    this.f57727d.a(s0Var);
                    int i15 = this.f57736m;
                    if (i15 != -1) {
                        int i16 = i15 - iA;
                        this.f57736m = i16;
                        if (i16 == 0) {
                            this.f57727d.e(false);
                            h(1);
                        }
                    }
                }
            } else if (e(s0Var, this.f57728e.f48979a, 9)) {
                h(f() ? 2 : 0);
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m0
    public void b() {
        this.f57729f = 0;
        this.f57730g = 0;
        this.f57734k = false;
        this.f57727d.b();
    }

    @Override // androidx.media3.extractor.ts.m0
    public void c(c1 c1Var, androidx.media3.extractor.u uVar, m0.e eVar) {
        this.f57731h = c1Var;
        this.f57727d.c(uVar, eVar);
    }

    public boolean d(boolean z10) {
        return this.f57729f == 3 && this.f57736m == -1 && !(z10 && (this.f57727d instanceof n)) && (!z10 || f());
    }
}