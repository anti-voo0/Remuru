package androidx.media3.extractor.mp3;

import androidx.annotation.q0;
import androidx.compose.runtime.snapshots.p0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.o0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t0;

/* JADX INFO: compiled from: XingSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class l implements i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f56017h = "XingSeeker";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f56018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f56019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f56020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f56021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f56022e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f56023f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    private final long[] f56024g;

    private l(long j10, int i10, long j11, int i11, long j12, @q0 long[] jArr) {
        this.f56018a = j10;
        this.f56019b = i10;
        this.f56020c = j11;
        this.f56021d = i11;
        this.f56022e = j12;
        this.f56024g = jArr;
        this.f56023f = j12 != -1 ? j10 + j12 : -1L;
    }

    @q0
    public static l c(k kVar, long j10, long j11) {
        long jA = kVar.a();
        if (jA == -9223372036854775807L) {
            return null;
        }
        long jMin = kVar.f56012c;
        if (jMin != -1 && j11 != -1 && j10 + jMin != j11) {
            long j12 = j11 - j10;
            StringBuilder sbA = p0.a("Data size mismatch between stream (", j12, ") and Xing frame (");
            sbA.append(kVar.f56012c);
            sbA.append("), using smaller value.");
            c0.h("XingSeeker", sbA.toString());
            jMin = Math.min(kVar.f56012c, j12);
        }
        o0.a aVar = kVar.f56010a;
        return new l(j10, aVar.f56353c, jA, aVar.f56356f, jMin, kVar.f56016g);
    }

    private long l(int i10) {
        return (this.f56020c * ((long) i10)) / 100;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long a(long j10) {
        long j11 = j10 - this.f56018a;
        if (!d() || j11 <= this.f56019b) {
            return 0L;
        }
        long[] jArr = this.f56024g;
        jArr.getClass();
        double d10 = (j11 * 256.0d) / this.f56022e;
        int iN = r1.n(jArr, (long) d10, true, true);
        long jL = l(iN);
        long j12 = jArr[iN];
        int i10 = iN + 1;
        long jL2 = l(i10);
        return Math.round((j12 == (iN == 99 ? 256L : jArr[i10]) ? 0.0d : (d10 - j12) / (r0 - j12)) * (jL2 - jL)) + jL;
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        if (!d()) {
            t0 t0Var = new t0(0L, this.f56018a + ((long) this.f56019b));
            return new s0.a(t0Var, t0Var);
        }
        long jY = r1.y(j10, 0L, this.f56020c);
        double d10 = (jY * 100.0d) / this.f56020c;
        double dA = 0.0d;
        if (d10 > 0.0d) {
            if (d10 >= 100.0d) {
                dA = 256.0d;
            } else {
                int i10 = (int) d10;
                long[] jArr = this.f56024g;
                jArr.getClass();
                double d11 = jArr[i10];
                dA = b0.f.a(i10 == 99 ? 256.0d : jArr[i10 + 1], d11, d10 - ((double) i10), d11);
            }
        }
        t0 t0Var2 = new t0(jY, this.f56018a + r1.y(Math.round((dA / 256.0d) * this.f56022e), this.f56019b, this.f56022e - 1));
        return new s0.a(t0Var2, t0Var2);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return this.f56024g != null;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long f() {
        return this.f56018a + ((long) this.f56019b);
    }

    @Override // androidx.media3.extractor.mp3.i
    public long h() {
        return this.f56023f;
    }

    @Override // androidx.media3.extractor.mp3.i
    public int j() {
        return this.f56021d;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f56020c;
    }
}