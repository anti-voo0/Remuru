package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r0;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.c;
import androidx.media3.extractor.ts.m0;

/* JADX INFO: compiled from: Ac4Reader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class f implements m {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f57246p = 0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f57247q = 1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57248r = 2;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final r0 f57249a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s0 f57250b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f57251c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57252d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f57253e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f57254f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private a1 f57255g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57256h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57257i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57258j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57259k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f57260l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private androidx.media3.common.m0 f57261m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f57262n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f57263o;

    public f(String str) {
        this(null, 0, str);
    }

    private boolean f(s0 s0Var, byte[] bArr, int i10) {
        int iMin = Math.min(s0Var.a(), i10 - this.f57257i);
        s0Var.w(bArr, this.f57257i, iMin);
        int i11 = this.f57257i + iMin;
        this.f57257i = i11;
        return i11 == i10;
    }

    @xc.m({"output"})
    private void g() {
        this.f57249a.q(0);
        c.C0460c c0460cG = androidx.media3.extractor.c.g(this.f57249a);
        androidx.media3.common.m0 m0Var = this.f57261m;
        if (m0Var == null || c0460cG.f55279c != m0Var.H || c0460cG.f55278b != m0Var.I || !"audio/ac4".equals(m0Var.f48328p)) {
            m0.b bVar = new m0.b();
            bVar.k0(this.f57254f);
            bVar.X(this.f57253e);
            bVar.A0("audio/ac4");
            bVar.U(c0460cG.f55279c);
            bVar.B0(c0460cG.f55278b);
            bVar.o0(this.f57251c);
            bVar.y0(this.f57252d);
            androidx.media3.common.m0 m0VarQ = bVar.Q();
            this.f57261m = m0VarQ;
            this.f57255g.e(m0VarQ);
        }
        this.f57262n = c0460cG.f55280d;
        this.f57260l = (((long) c0460cG.f55281e) * 1000000) / ((long) this.f57261m.I);
    }

    private boolean h(s0 s0Var) {
        int iU;
        while (true) {
            if (s0Var.a() <= 0) {
                return false;
            }
            if (this.f57258j) {
                iU = s0Var.U();
                this.f57258j = iU == 172;
                if (iU == 64 || iU == 65) {
                    break;
                }
            } else {
                this.f57258j = s0Var.U() == 172;
            }
        }
        this.f57259k = iU == 65;
        return true;
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        this.f57255g.getClass();
        while (s0Var.a() > 0) {
            int i10 = this.f57256h;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 == 2) {
                        int iMin = Math.min(s0Var.a(), this.f57262n - this.f57257i);
                        this.f57255g.b(s0Var, iMin);
                        int i11 = this.f57257i + iMin;
                        this.f57257i = i11;
                        if (i11 == this.f57262n) {
                            com.google.common.base.j0.g0(this.f57263o != -9223372036854775807L);
                            this.f57255g.g(this.f57263o, 1, this.f57262n, 0, null);
                            this.f57263o += this.f57260l;
                            this.f57256h = 0;
                        }
                    }
                } else if (f(s0Var, this.f57250b.f(), 16)) {
                    g();
                    this.f57250b.j0(0);
                    this.f57255g.b(this.f57250b, 16);
                    this.f57256h = 2;
                }
            } else if (h(s0Var)) {
                this.f57256h = 1;
                this.f57250b.f()[0] = -84;
                this.f57250b.f()[1] = (byte) (this.f57259k ? 65 : 64);
                this.f57257i = 2;
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57256h = 0;
        this.f57257i = 0;
        this.f57258j = false;
        this.f57259k = false;
        this.f57263o = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57254f = eVar.b();
        this.f57255g = uVar.b(eVar.c(), 1);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57263o = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }

    public f(@androidx.annotation.q0 String str, int i10, String str2) {
        r0 r0Var = new r0(new byte[16], 16);
        this.f57249a = r0Var;
        this.f57250b = new s0(r0Var.f48979a);
        this.f57256h = 0;
        this.f57257i = 0;
        this.f57258j = false;
        this.f57259k = false;
        this.f57263o = -9223372036854775807L;
        this.f57251c = str;
        this.f57252d = i10;
        this.f57253e = str2;
    }
}