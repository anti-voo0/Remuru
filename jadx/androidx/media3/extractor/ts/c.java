package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.b;
import androidx.media3.extractor.ts.m0;
import java.util.Objects;

/* JADX INFO: compiled from: Ac3Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c implements m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f57180o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f57181p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f57182q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57183r = 128;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f57184a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f57185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f57186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57187d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f57188e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57189f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a1 f57190g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57191h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57192i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57193j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f57194k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private androidx.media3.common.m0 f57195l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57196m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f57197n;

    public c(String str) {
        this(null, 0, str);
    }

    private boolean f(s0 s0Var, byte[] bArr, int i10) {
        int iMin = Math.min(s0Var.a(), i10 - this.f57192i);
        s0Var.w(bArr, this.f57192i, iMin);
        int i11 = this.f57192i + iMin;
        this.f57192i = i11;
        return i11 == i10;
    }

    @xc.m({"output"})
    private void g() {
        this.f57184a.q(0);
        b.C0459b c0459bF = androidx.media3.extractor.b.f(this.f57184a);
        androidx.media3.common.m0 m0Var = this.f57195l;
        if (m0Var == null || c0459bF.f55215d != m0Var.H || c0459bF.f55214c != m0Var.I || !Objects.equals(c0459bF.f55212a, m0Var.f48328p)) {
            m0.b bVar = new m0.b();
            bVar.k0(this.f57189f);
            bVar.X(this.f57188e);
            bVar.A0(c0459bF.f55212a);
            bVar.U(c0459bF.f55215d);
            bVar.B0(c0459bF.f55214c);
            bVar.o0(this.f57186c);
            bVar.y0(this.f57187d);
            bVar.u0(c0459bF.f55218g);
            if ("audio/ac3".equals(c0459bF.f55212a)) {
                bVar.T(c0459bF.f55218g);
            }
            androidx.media3.common.m0 m0VarQ = bVar.Q();
            this.f57195l = m0VarQ;
            this.f57190g.e(m0VarQ);
        }
        this.f57196m = c0459bF.f55216e;
        this.f57194k = (((long) c0459bF.f55217f) * 1000000) / ((long) this.f57195l.I);
    }

    private boolean h(s0 s0Var) {
        while (true) {
            if (s0Var.a() <= 0) {
                return false;
            }
            if (this.f57193j) {
                int iU = s0Var.U();
                if (iU == 119) {
                    this.f57193j = false;
                    return true;
                }
                this.f57193j = iU == 11;
            } else {
                this.f57193j = s0Var.U() == 11;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        this.f57190g.getClass();
        while (s0Var.a() > 0) {
            int i10 = this.f57191h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(s0Var.a(), this.f57196m - this.f57192i);
                        this.f57190g.b(s0Var, iMin);
                        int i11 = this.f57192i + iMin;
                        this.f57192i = i11;
                        if (i11 == this.f57196m) {
                            com.google.common.base.j0.g0(this.f57197n != -9223372036854775807L);
                            this.f57190g.g(this.f57197n, 1, this.f57196m, 0, null);
                            this.f57197n += this.f57194k;
                            this.f57191h = 0;
                        }
                    }
                } else if (f(s0Var, this.f57185b.f(), 128)) {
                    g();
                    this.f57185b.j0(0);
                    this.f57190g.b(this.f57185b, 128);
                    this.f57191h = 2;
                }
            } else if (h(s0Var)) {
                this.f57191h = 1;
                this.f57185b.f()[0] = com.google.common.base.c.f81822m;
                this.f57185b.f()[1] = 119;
                this.f57192i = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57191h = 0;
        this.f57192i = 0;
        this.f57193j = false;
        this.f57197n = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57189f = eVar.b();
        this.f57190g = uVar.b(eVar.c(), 1);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57197n = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }

    public c(@androidx.annotation.q0 String str, int i10, String str2) {
        r0 r0Var = new r0(new byte[128], 128);
        this.f57184a = r0Var;
        this.f57185b = new s0(r0Var.f48979a);
        this.f57191h = 0;
        this.f57197n = -9223372036854775807L;
        this.f57186c = str;
        this.f57187d = i10;
        this.f57188e = str2;
    }
}