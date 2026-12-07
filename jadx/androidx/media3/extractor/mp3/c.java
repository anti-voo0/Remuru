package androidx.media3.extractor.mp3;

import android.util.Pair;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t0;

/* JADX INFO: compiled from: MlltSeeker.java */
/* JADX INFO: loaded from: classes3.dex */
final class c implements i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long[] f55964a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long[] f55965b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f55966c;

    private c(long[] jArr, long[] jArr2, long j10) {
        this.f55964a = jArr;
        this.f55965b = jArr2;
        this.f55966c = j10 == -9223372036854775807L ? r1.N1(jArr2[jArr2.length - 1]) : j10;
    }

    public static c c(long j10, androidx.media3.extractor.metadata.id3.l lVar, long j11) {
        int length = lVar.f55685e.length;
        int i10 = length + 1;
        long[] jArr = new long[i10];
        long[] jArr2 = new long[i10];
        jArr[0] = j10;
        long j12 = 0;
        jArr2[0] = 0;
        for (int i11 = 1; i11 <= length; i11++) {
            int i12 = i11 - 1;
            j10 += (long) (lVar.f55683c + lVar.f55685e[i12]);
            j12 += (long) (lVar.f55684d + lVar.f55686f[i12]);
            jArr[i11] = j10;
            jArr2[i11] = j12;
        }
        return new c(jArr, jArr2, j11);
    }

    private static Pair<Long, Long> l(long j10, long[] jArr, long[] jArr2) {
        int iN = r1.n(jArr, j10, true, true);
        long j11 = jArr[iN];
        long j12 = jArr2[iN];
        int i10 = iN + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) ((jArr[i10] == j11 ? 0.0d : (j10 - j11) / (r6 - j11)) * (jArr2[i10] - j12))) + j12));
    }

    @Override // androidx.media3.extractor.mp3.i
    public long a(long j10) {
        return r1.N1(((Long) l(j10, this.f55964a, this.f55965b).second).longValue());
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        Pair<Long, Long> pairL = l(r1.Q2(r1.y(j10, 0L, this.f55966c)), this.f55965b, this.f55964a);
        t0 t0Var = new t0(r1.N1(((Long) pairL.first).longValue()), ((Long) pairL.second).longValue());
        return new s0.a(t0Var, t0Var);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return true;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long f() {
        return 0L;
    }

    @Override // androidx.media3.extractor.mp3.i
    public long h() {
        return -1L;
    }

    @Override // androidx.media3.extractor.mp3.i
    public int j() {
        return -2147483647;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f55966c;
    }
}