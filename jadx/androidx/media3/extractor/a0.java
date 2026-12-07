package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.b0;
import androidx.media3.extractor.s0;

/* JADX INFO: compiled from: FlacSeekTableSeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class a0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b0 f55094a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f55095b;

    public a0(b0 b0Var, long j10) {
        this.f55094a = b0Var;
        this.f55095b = j10;
    }

    private t0 c(long j10, long j11) {
        return new t0((j10 * 1000000) / ((long) this.f55094a.f55225e), this.f55095b + j11);
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        this.f55094a.f55231k.getClass();
        b0 b0Var = this.f55094a;
        b0.a aVar = b0Var.f55231k;
        long[] jArr = aVar.f55233a;
        long[] jArr2 = aVar.f55234b;
        int iN = r1.n(jArr, b0Var.l(j10), true, false);
        t0 t0VarC = c(iN == -1 ? 0L : jArr[iN], iN != -1 ? jArr2[iN] : 0L);
        if (t0VarC.f56491a == j10 || iN == jArr.length - 1) {
            return new s0.a(t0VarC, t0VarC);
        }
        int i10 = iN + 1;
        return new s0.a(t0VarC, c(jArr[i10], jArr2[i10]));
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return true;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f55094a.h();
    }
}