package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.common.util.r1;
import androidx.media3.extractor.s0;

/* JADX INFO: compiled from: IndexSeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class n0 implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final androidx.media3.common.util.d0 f56334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.media3.common.util.d0 f56335b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f56336c;

    public n0(long[] jArr, long[] jArr2, long j10) {
        com.google.common.base.j0.d(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f56334a = new androidx.media3.common.util.d0(length);
            this.f56335b = new androidx.media3.common.util.d0(length);
        } else {
            int i10 = length + 1;
            androidx.media3.common.util.d0 d0Var = new androidx.media3.common.util.d0(i10);
            this.f56334a = d0Var;
            androidx.media3.common.util.d0 d0Var2 = new androidx.media3.common.util.d0(i10);
            this.f56335b = d0Var2;
            d0Var.a(0L);
            d0Var2.a(0L);
        }
        this.f56334a.b(jArr);
        this.f56335b.b(jArr2);
        this.f56336c = j10;
    }

    public long a(long j10) {
        if (this.f56335b.d() == 0) {
            return -9223372036854775807L;
        }
        return this.f56335b.c(r1.k(this.f56334a, j10, true, true));
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        if (this.f56335b.d() == 0) {
            t0 t0Var = t0.f56490c;
            return new s0.a(t0Var, t0Var);
        }
        int iK = r1.k(this.f56335b, j10, true, true);
        long jC = this.f56335b.c(iK);
        t0 t0Var2 = new t0(jC, this.f56334a.c(iK));
        if (jC == j10 || iK == this.f56335b.d() - 1) {
            return new s0.a(t0Var2, t0Var2);
        }
        int i10 = iK + 1;
        return new s0.a(t0Var2, new t0(this.f56335b.c(i10), this.f56334a.c(i10)));
    }

    public void c(long j10, long j11) {
        if (this.f56335b.d() == 0 && j10 > 0) {
            this.f56334a.a(0L);
            this.f56335b.a(0L);
        }
        this.f56334a.a(j11);
        this.f56335b.a(j10);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return this.f56335b.d() > 0;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f56336c;
    }

    public boolean l(long j10, long j11) {
        if (this.f56335b.d() == 0) {
            return false;
        }
        androidx.media3.common.util.d0 d0Var = this.f56335b;
        return j10 - d0Var.c(d0Var.d() - 1) < j11;
    }

    public void m(long j10) {
        this.f56336c = j10;
    }
}