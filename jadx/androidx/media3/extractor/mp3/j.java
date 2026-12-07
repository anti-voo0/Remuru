package androidx.media3.extractor.mp3;

import androidx.annotation.q0;
import androidx.compose.runtime.snapshots.p0;
import androidx.media3.common.util.c0;
import androidx.media3.common.util.r1;
import androidx.media3.common.util.s0;
import androidx.media3.extractor.o0;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t0;

/* JADX INFO: compiled from: VbriSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class j implements i {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f56003g = "VbriSeeker";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f56004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f56005b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f56006c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f56007d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f56008e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f56009f;

    private j(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.f56004a = jArr;
        this.f56005b = jArr2;
        this.f56006c = j10;
        this.f56007d = j11;
        this.f56008e = j12;
        this.f56009f = i10;
    }

    @q0
    public static j c(long j10, long j11, o0.a aVar, s0 s0Var) {
        int iU;
        s0Var.l0(6);
        int iB = s0Var.B();
        long j12 = j11 + ((long) aVar.f56353c);
        long jMax = ((long) iB) + j12;
        int iB2 = s0Var.B();
        if (iB2 <= 0) {
            return null;
        }
        long jK2 = r1.k2((((long) iB2) * ((long) aVar.f56357g)) - 1, aVar.f56354d);
        int iC0 = s0Var.c0();
        int iC02 = s0Var.c0();
        int iC03 = s0Var.c0();
        s0Var.l0(2);
        int i10 = iC02;
        long[] jArr = new long[iC0];
        long[] jArr2 = new long[iC0];
        int i11 = 0;
        long j13 = j11 + ((long) aVar.f56353c);
        while (i11 < iC0) {
            long[] jArr3 = jArr2;
            long[] jArr4 = jArr;
            jArr4[i11] = (((long) i11) * jK2) / ((long) iC0);
            jArr3[i11] = j13;
            if (iC03 == 1) {
                iU = s0Var.U();
            } else if (iC03 == 2) {
                iU = s0Var.c0();
            } else if (iC03 == 3) {
                iU = s0Var.X();
            } else {
                if (iC03 != 4) {
                    return null;
                }
                iU = s0Var.Y();
            }
            int i12 = i11;
            int i13 = i10;
            j13 += ((long) iU) * ((long) i13);
            i10 = i13;
            i11 = i12 + 1;
            iC0 = iC0;
            jArr = jArr4;
            jArr2 = jArr3;
        }
        long[] jArr5 = jArr2;
        long[] jArr6 = jArr;
        if (j10 != -1 && j10 != jMax) {
            StringBuilder sbA = p0.a("VBRI data size mismatch: ", j10, ", ");
            sbA.append(jMax);
            c0.n("VbriSeeker", sbA.toString());
        }
        if (jMax != j13) {
            StringBuilder sbA2 = p0.a("VBRI bytes and ToC mismatch (using max): ", jMax, ", ");
            sbA2.append(j13);
            sbA2.append("\nSeeking will be inaccurate.");
            c0.n("VbriSeeker", sbA2.toString());
            jMax = Math.max(jMax, j13);
        }
        return new j(jArr6, jArr5, jK2, j12, jMax, aVar.f56356f);
    }

    @Override // androidx.media3.extractor.mp3.i
    public long a(long j10) {
        return this.f56004a[r1.n(this.f56005b, j10, true, true)];
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        int iN = r1.n(this.f56004a, j10, true, true);
        long[] jArr = this.f56004a;
        long j11 = jArr[iN];
        long[] jArr2 = this.f56005b;
        t0 t0Var = new t0(j11, jArr2[iN]);
        if (j11 >= j10 || iN == jArr.length - 1) {
            return new s0.a(t0Var, t0Var);
        }
        int i10 = iN + 1;
        return new s0.a(t0Var, new t0(jArr[i10], jArr2[i10]));
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return true;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long f() {
        return this.f56007d;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long h() {
        return this.f56008e;
    }

    @Override // androidx.media3.extractor.mp3.i
    public int j() {
        return this.f56009f;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f56006c;
    }
}