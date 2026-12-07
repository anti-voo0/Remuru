package androidx.media3.extractor.ts;

import androidx.media3.common.m0;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.o0;
import androidx.media3.extractor.ts.m0;

/* JADX INFO: compiled from: MpegAudioReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class t implements m {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f57638o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f57639p = 1;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int f57640q = 2;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int f57641r = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s0 f57642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final o0.a f57643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.q0
    private final String f57644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f57645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f57646e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a1 f57647f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f57648g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57649h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57650i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f57651j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f57652k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f57653l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f57654m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f57655n;

    public t(String str) {
        this(null, 0, str);
    }

    private void f(s0 s0Var) {
        byte[] bArrF = s0Var.f();
        int iJ = s0Var.j();
        for (int iG = s0Var.g(); iG < iJ; iG++) {
            byte b10 = bArrF[iG];
            boolean z10 = (b10 & 255) == 255;
            boolean z11 = this.f57652k && (b10 & 224) == 224;
            this.f57652k = z10;
            if (z11) {
                s0Var.j0(iG + 1);
                this.f57652k = false;
                this.f57642a.f()[1] = bArrF[iG];
                this.f57650i = 2;
                this.f57649h = 1;
                return;
            }
        }
        s0Var.j0(iJ);
    }

    @xc.m({"output"})
    private void g(s0 s0Var) {
        int iMin = Math.min(s0Var.a(), this.f57654m - this.f57650i);
        this.f57647f.b(s0Var, iMin);
        int i10 = this.f57650i + iMin;
        this.f57650i = i10;
        if (i10 < this.f57654m) {
            return;
        }
        com.google.common.base.j0.g0(this.f57655n != -9223372036854775807L);
        this.f57647f.g(this.f57655n, 1, this.f57654m, 0, null);
        this.f57655n += this.f57653l;
        this.f57650i = 0;
        this.f57649h = 0;
    }

    @xc.m({"output"})
    private void h(s0 s0Var) {
        int iMin = Math.min(s0Var.a(), 4 - this.f57650i);
        s0Var.w(this.f57642a.f(), this.f57650i, iMin);
        int i10 = this.f57650i + iMin;
        this.f57650i = i10;
        if (i10 < 4) {
            return;
        }
        this.f57642a.j0(0);
        if (!this.f57643b.a(this.f57642a.B())) {
            this.f57650i = 0;
            this.f57649h = 1;
            return;
        }
        o0.a aVar = this.f57643b;
        this.f57654m = aVar.f56353c;
        if (!this.f57651j) {
            this.f57653l = (((long) aVar.f56357g) * 1000000) / ((long) aVar.f56354d);
            m0.b bVar = new m0.b();
            bVar.k0(this.f57648g);
            bVar.X(this.f57646e);
            bVar.A0(this.f57643b.f56352b);
            bVar.p0(4096);
            bVar.U(this.f57643b.f56355e);
            bVar.B0(this.f57643b.f56354d);
            bVar.o0(this.f57644c);
            bVar.y0(this.f57645d);
            this.f57647f.e(bVar.Q());
            this.f57651j = true;
        }
        this.f57642a.j0(0);
        this.f57647f.b(this.f57642a, 4);
        this.f57649h = 2;
    }

    @Override // androidx.media3.extractor.ts.m
    public void a(s0 s0Var) {
        this.f57647f.getClass();
        while (s0Var.a() > 0) {
            int i10 = this.f57649h;
            if (i10 == 0) {
                f(s0Var);
            } else if (i10 == 1) {
                h(s0Var);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException();
                }
                g(s0Var);
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m
    public void b() {
        this.f57649h = 0;
        this.f57650i = 0;
        this.f57652k = false;
        this.f57655n = -9223372036854775807L;
    }

    @Override // androidx.media3.extractor.ts.m
    public void c(androidx.media3.extractor.u uVar, m0.e eVar) {
        eVar.a();
        this.f57648g = eVar.b();
        this.f57647f = uVar.b(eVar.c(), 1);
    }

    @Override // androidx.media3.extractor.ts.m
    public void d(long j10, int i10) {
        this.f57655n = j10;
    }

    @Override // androidx.media3.extractor.ts.m
    public void e(boolean z10) {
    }

    public t(@androidx.annotation.q0 String str, int i10, String str2) {
        this.f57649h = 0;
        s0 s0Var = new s0(4);
        this.f57642a = s0Var;
        s0Var.f()[0] = -1;
        this.f57643b = new o0.a();
        this.f57655n = -9223372036854775807L;
        this.f57644c = str;
        this.f57645d = i10;
        this.f57646e = str2;
    }
}