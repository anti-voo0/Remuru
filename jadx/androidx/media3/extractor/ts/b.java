package androidx.media3.extractor.ts;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.ts.m0;
import java.io.IOException;

/* JADX INFO: compiled from: Ac3Extractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class b implements androidx.media3.extractor.s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.media3.extractor.x f57173g = new a();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f57174h = 8192;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f57175i = 2935;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f57176j = 2786;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f57177d = new c("audio/ac3");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f57178e = new s0(f57176j);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57179f;

    public static /* synthetic */ androidx.media3.extractor.s[] g() {
        return new androidx.media3.extractor.s[]{new b()};
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f57179f = false;
        this.f57177d.b();
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int i10 = tVar.read(this.f57178e.f(), 0, f57176j);
        if (i10 == -1) {
            return -1;
        }
        this.f57178e.j0(0);
        this.f57178e.i0(i10);
        if (!this.f57179f) {
            this.f57177d.d(0L, 4);
            this.f57179f = true;
        }
        this.f57177d.a(this.f57178e);
        return 0;
    }

    @Override // androidx.media3.extractor.s
    public boolean e(androidx.media3.extractor.t tVar) throws IOException {
        s0 s0Var = new s0(10);
        int i10 = 0;
        while (true) {
            tVar.j(s0Var.f(), 0, 10);
            s0Var.j0(0);
            if (s0Var.X() != 4801587) {
                break;
            }
            s0Var.l0(3);
            int iT = s0Var.T();
            i10 += iT + 10;
            tVar.q(iT);
        }
        tVar.o();
        tVar.q(i10);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            tVar.j(s0Var.f(), 0, 6);
            s0Var.j0(0);
            if (s0Var.c0() != f57175i) {
                tVar.o();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                tVar.q(i12);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iG = androidx.media3.extractor.b.g(s0Var.f());
                if (iG == -1) {
                    return false;
                }
                tVar.q(iG - 6);
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        this.f57177d.c(uVar, new m0.e(0, 1));
        uVar.o();
        uVar.t(new s0.b(-9223372036854775807L));
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}