package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.s0;
import java.util.Arrays;

/* JADX INFO: compiled from: ChunkIndex.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class g implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f55468a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f55469b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long[] f55470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long[] f55471d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f55472e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f55473f;

    public g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f55469b = iArr;
        this.f55470c = jArr;
        this.f55471d = jArr2;
        this.f55472e = jArr3;
        int length = iArr.length;
        this.f55468a = length;
        if (length > 0) {
            this.f55473f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f55473f = 0L;
        }
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        int iC = c(j10);
        long[] jArr = this.f55472e;
        long j11 = jArr[iC];
        long[] jArr2 = this.f55470c;
        t0 t0Var = new t0(j11, jArr2[iC]);
        if (j11 >= j10 || iC == this.f55468a - 1) {
            return new s0.a(t0Var, t0Var);
        }
        int i10 = iC + 1;
        return new s0.a(t0Var, new t0(jArr[i10], jArr2[i10]));
    }

    public int c(long j10) {
        return r1.n(this.f55472e, j10, true, true);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return true;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f55473f;
    }

    public String toString() {
        return "ChunkIndex(length=" + this.f55468a + ", sizes=" + Arrays.toString(this.f55469b) + ", offsets=" + Arrays.toString(this.f55470c) + ", timeUs=" + Arrays.toString(this.f55472e) + ", durationsUs=" + Arrays.toString(this.f55471d) + ")";
    }
}