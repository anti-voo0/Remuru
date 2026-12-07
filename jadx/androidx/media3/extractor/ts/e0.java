package androidx.media3.extractor.ts;

import androidx.media3.common.util.c1;
import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.ts.m0;

/* JADX INFO: compiled from: SectionReader.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e0 implements m0 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f57237j = 3;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int f57238k = 32;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int f57239l = 4098;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f57240d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f57241e = new s0(32);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f57242f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f57243g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f57244h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f57245i;

    public e0(d0 d0Var) {
        this.f57240d = d0Var;
    }

    @Override // androidx.media3.extractor.ts.m0
    public void a(s0 s0Var, int i10) {
        boolean z10 = (i10 & 1) != 0;
        int iG = z10 ? s0Var.g() + s0Var.U() : -1;
        if (this.f57245i) {
            if (!z10) {
                return;
            }
            this.f57245i = false;
            s0Var.j0(iG);
            this.f57243g = 0;
        }
        while (s0Var.a() > 0) {
            int i11 = this.f57243g;
            if (i11 < 3) {
                if (i11 == 0) {
                    int iU = s0Var.U();
                    s0Var.j0(s0Var.g() - 1);
                    if (iU == 255) {
                        this.f57245i = true;
                        return;
                    }
                }
                int iMin = Math.min(s0Var.a(), 3 - this.f57243g);
                s0Var.w(this.f57241e.f(), this.f57243g, iMin);
                int i12 = this.f57243g + iMin;
                this.f57243g = i12;
                if (i12 == 3) {
                    this.f57241e.j0(0);
                    this.f57241e.i0(3);
                    this.f57241e.l0(1);
                    int iU2 = this.f57241e.U();
                    int iU3 = this.f57241e.U();
                    this.f57244h = (iU2 & 128) != 0;
                    this.f57242f = (((iU2 & 15) << 8) | iU3) + 3;
                    int iB = this.f57241e.b();
                    int i13 = this.f57242f;
                    if (iB < i13) {
                        this.f57241e.d(Math.min(f57239l, Math.max(i13, this.f57241e.b() * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(s0Var.a(), this.f57242f - this.f57243g);
                s0Var.w(this.f57241e.f(), this.f57243g, iMin2);
                int i14 = this.f57243g + iMin2;
                this.f57243g = i14;
                int i15 = this.f57242f;
                if (i14 != i15) {
                    continue;
                } else {
                    if (!this.f57244h) {
                        this.f57241e.i0(i15);
                    } else {
                        if (r1.G(this.f57241e.f(), 0, this.f57242f, -1) != 0) {
                            this.f57245i = true;
                            return;
                        }
                        this.f57241e.i0(this.f57242f - 4);
                    }
                    this.f57241e.j0(0);
                    this.f57240d.a(this.f57241e);
                    this.f57243g = 0;
                }
            }
        }
    }

    @Override // androidx.media3.extractor.ts.m0
    public void b() {
        this.f57245i = true;
    }

    @Override // androidx.media3.extractor.ts.m0
    public void c(c1 c1Var, androidx.media3.extractor.u uVar, m0.e eVar) {
        this.f57240d.c(c1Var, uVar, eVar);
        this.f57245i = true;
    }
}