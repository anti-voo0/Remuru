package androidx.media3.extractor.text;

import androidx.annotation.q0;
import androidx.media3.common.b0;
import androidx.media3.common.h1;
import androidx.media3.common.m0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.a1;
import androidx.media3.extractor.text.q;
import com.google.common.base.j0;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: SubtitleTranscodingTrackOutput.java */
/* JADX INFO: loaded from: classes3.dex */
final class u implements a1 {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f57005n = "SubtitleTranscodingTO";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final a1 f57006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final q.a f57007e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @q0
    private q f57013k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private m0 f57014l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f57015m;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final c f57008f = new c();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f57010h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f57011i = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f57012j = r1.f48988f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final s0 f57009g = new s0();

    public u(a1 a1Var, q.a aVar) {
        this.f57006d = a1Var;
        this.f57007e = aVar;
    }

    private void i(int i10) {
        int length = this.f57012j.length;
        int i11 = this.f57011i;
        if (length - i11 >= i10) {
            return;
        }
        int i12 = i11 - this.f57010h;
        int iMax = Math.max(i12 * 2, i10 + i12);
        byte[] bArr = this.f57012j;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.f57010h, bArr2, 0, i12);
        this.f57010h = 0;
        this.f57011i = i12;
        this.f57012j = bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(d dVar, long j10, int i10) {
        this.f57014l.getClass();
        byte[] bArrA = this.f57008f.a(dVar.f56629a, dVar.f56631c);
        s0 s0Var = this.f57009g;
        s0Var.getClass();
        s0Var.h0(bArrA, bArrA.length);
        this.f57006d.b(this.f57009g, bArrA.length);
        long j11 = dVar.f56630b;
        if (j11 == -9223372036854775807L) {
            j0.g0(this.f57014l.f48333u == Long.MAX_VALUE);
        } else {
            long j12 = this.f57014l.f48333u;
            j10 = j12 == Long.MAX_VALUE ? j10 + j11 : j11 + j12;
        }
        this.f57006d.g(j10, i10 | 1, bArrA.length, 0, null);
    }

    @Override // androidx.media3.extractor.a1
    public void a(s0 s0Var, int i10, int i11) {
        if (this.f57013k == null) {
            this.f57006d.a(s0Var, i10, i11);
            return;
        }
        i(i10);
        s0Var.w(this.f57012j, this.f57011i, i10);
        this.f57011i += i10;
    }

    @Override // androidx.media3.extractor.a1
    public int d(b0 b0Var, int i10, boolean z10, int i11) throws IOException {
        if (this.f57013k == null) {
            return this.f57006d.d(b0Var, i10, z10, i11);
        }
        i(i10);
        int i12 = b0Var.read(this.f57012j, this.f57011i, i10);
        if (i12 != -1) {
            this.f57011i += i12;
            return i12;
        }
        if (z10) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // androidx.media3.extractor.a1
    public void e(m0 m0Var) {
        m0Var.f48328p.getClass();
        j0.d(h1.n(m0Var.f48328p) == 3);
        if (!m0Var.equals(this.f57014l)) {
            this.f57014l = m0Var;
            this.f57013k = this.f57007e.a(m0Var) ? this.f57007e.c(m0Var) : null;
        }
        if (this.f57013k == null) {
            this.f57006d.e(m0Var);
            return;
        }
        a1 a1Var = this.f57006d;
        m0.b bVarB = m0Var.b();
        bVarB.A0("application/x-media3-cues");
        bVarB.V(m0Var.f48328p);
        bVarB.E0(Long.MAX_VALUE);
        bVarB.Z(this.f57007e.b(m0Var));
        a1Var.e(bVarB.Q());
    }

    @Override // androidx.media3.extractor.a1
    public void g(final long j10, final int i10, int i11, int i12, @q0 a1.a aVar) {
        if (this.f57013k == null) {
            this.f57006d.g(j10, i10, i11, i12, aVar);
            return;
        }
        j0.e(aVar == null, "DRM on subtitles is not supported");
        int i13 = (this.f57011i - i12) - i11;
        try {
            this.f57013k.a(this.f57012j, i13, i11, q.b.b(), new androidx.media3.common.util.r() { // from class: androidx.media3.extractor.text.t
                @Override // androidx.media3.common.util.r
                public final void accept(Object obj) {
                    this.f56849a.j((d) obj, j10, i10);
                }
            });
        } catch (RuntimeException e10) {
            if (!this.f57015m) {
                throw e10;
            }
            c0.o("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", e10);
        }
        int i14 = i13 + i11;
        this.f57010h = i14;
        if (i14 == this.f57011i) {
            this.f57010h = 0;
            this.f57011i = 0;
        }
    }

    public void k() {
        q qVar = this.f57013k;
        if (qVar != null) {
            qVar.reset();
        }
    }

    public void l(boolean z10) {
        this.f57015m = z10;
    }
}