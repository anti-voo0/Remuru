package androidx.media3.extractor.ts;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.ts.m0;
import java.io.IOException;

/* JADX INFO: compiled from: Ac4Extractor.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class e implements androidx.media3.extractor.s {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final androidx.media3.extractor.x f57230g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f57231h = 8192;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f57232i = 16384;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f57233j = 7;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final f f57234d = new f("audio/ac4");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final s0 f57235e = new s0(16384);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f57236f;

    public static /* synthetic */ androidx.media3.extractor.s[] g() {
        return new androidx.media3.extractor.s[]{new e()};
    }

    @Override // androidx.media3.extractor.s
    public void a(long j10, long j11) {
        this.f57236f = false;
        this.f57234d.b();
    }

    @Override // androidx.media3.extractor.s
    public int d(androidx.media3.extractor.t tVar, androidx.media3.extractor.q0 q0Var) throws IOException {
        int i10 = tVar.read(this.f57235e.f(), 0, 16384);
        if (i10 == -1) {
            return -1;
        }
        this.f57235e.j0(0);
        this.f57235e.i0(i10);
        if (!this.f57236f) {
            this.f57234d.d(0L, 4);
            this.f57236f = true;
        }
        this.f57234d.a(this.f57235e);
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
            tVar.j(s0Var.f(), 0, 7);
            s0Var.j0(0);
            int iC0 = s0Var.c0();
            if (iC0 == 44096 || iC0 == 44097) {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                int iH = androidx.media3.extractor.c.h(s0Var.f(), iC0);
                if (iH == -1) {
                    return false;
                }
                tVar.q(iH - 7);
            } else {
                tVar.o();
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                tVar.q(i12);
                i11 = 0;
            }
        }
    }

    @Override // androidx.media3.extractor.s
    public void f(androidx.media3.extractor.u uVar) {
        this.f57234d.c(uVar, new m0.e(0, 1));
        uVar.o();
        uVar.t(new s0.b(-9223372036854775807L));
    }

    @Override // androidx.media3.extractor.s
    public void release() {
    }
}