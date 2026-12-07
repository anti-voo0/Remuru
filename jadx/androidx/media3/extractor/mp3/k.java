package androidx.media3.extractor.mp3;

import androidx.annotation.q0;
import androidx.media3.common.g1;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.o0;

/* JADX INFO: compiled from: XingFrame.java */
/* JADX INFO: loaded from: classes3.dex */
final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o0.a f56010a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f56011b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f56012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @q0
    public final h f56013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f56014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f56015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    public final long[] f56016g;

    private k(o0.a aVar, long j10, long j11, @q0 long[] jArr, @q0 h hVar, int i10, int i11) {
        this.f56010a = new o0.a(aVar);
        this.f56011b = j10;
        this.f56012c = j11;
        this.f56016g = jArr;
        this.f56013d = hVar;
        this.f56014e = i10;
        this.f56015f = i11;
    }

    public static k c(o0.a aVar, s0 s0Var) {
        long[] jArr;
        int i10;
        int i11;
        int iB = s0Var.B();
        int iY = (iB & 1) != 0 ? s0Var.Y() : -1;
        long jW = (iB & 2) != 0 ? s0Var.W() : -1L;
        h hVarD = null;
        if ((iB & 4) == 4) {
            long[] jArr2 = new long[100];
            for (int i12 = 0; i12 < 100; i12++) {
                jArr2[i12] = s0Var.U();
            }
            jArr = jArr2;
        } else {
            jArr = null;
        }
        if ((iB & 8) != 0) {
            s0Var.l0(4);
        }
        if (s0Var.a() >= 24) {
            s0Var.l0(11);
            hVarD = h.d(s0Var.A(), s0Var.c0(), s0Var.c0());
            s0Var.l0(2);
            int iX = s0Var.X();
            i11 = iX & org.apache.tools.zip.d.f116354h2;
            i10 = (16773120 & iX) >> 12;
        } else {
            i10 = -1;
            i11 = -1;
        }
        return new k(aVar, iY, jW, jArr, hVarD, i10, i11);
    }

    public long a() {
        long j10 = this.f56011b;
        if (j10 == -1 || j10 == 0) {
            return -9223372036854775807L;
        }
        o0.a aVar = this.f56010a;
        return r1.k2((j10 * ((long) aVar.f56357g)) - 1, aVar.f56354d);
    }

    @q0
    public g1 b() {
        h hVar = this.f56013d;
        if (hVar != null) {
            return new g1(hVar);
        }
        return null;
    }
}