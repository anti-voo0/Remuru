package androidx.media3.extractor;

import androidx.media3.common.util.h1;
import androidx.media3.extractor.s0;

/* JADX INFO: compiled from: ConstantBitrateSeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class j implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f55496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f55497b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f55498c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f55499d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f55500e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f55501f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f55502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f55503h;

    public j(long j10, long j11, int i10, int i11) {
        this(j10, j11, i10, i11, false, true);
    }

    private long c(long j10) {
        long j11 = (j10 * ((long) this.f55500e)) / 8000000;
        int i10 = this.f55498c;
        long jMin = (j11 / ((long) i10)) * ((long) i10);
        long j12 = this.f55499d;
        if (j12 != -1) {
            jMin = Math.min(jMin, j12 - ((long) i10));
        }
        return this.f55497b + Math.max(jMin, 0L);
    }

    private static long m(long j10, long j11, int i10) {
        return (Math.max(0L, j10 - j11) * 8000000) / ((long) i10);
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        if (this.f55499d == -1 && !this.f55502g) {
            t0 t0Var = new t0(0L, this.f55497b);
            return new s0.a(t0Var, t0Var);
        }
        long jC = c(j10);
        long jL = l(jC);
        t0 t0Var2 = new t0(jL, jC);
        if (this.f55499d != -1 && jL < j10) {
            int i10 = this.f55498c;
            if (((long) i10) + jC < this.f55496a) {
                long j11 = jC + ((long) i10);
                return new s0.a(t0Var2, new t0(l(j11), j11));
            }
        }
        return new s0.a(t0Var2, t0Var2);
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return this.f55499d != -1 || this.f55502g;
    }

    @Override // androidx.media3.extractor.s0
    public boolean g() {
        return this.f55503h;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f55501f;
    }

    public long l(long j10) {
        return m(j10, this.f55497b, this.f55500e);
    }

    public j(long j10, long j11, int i10, int i11, boolean z10) {
        this(j10, j11, i10, i11, z10, true);
    }

    protected j(long j10, long j11, int i10, int i11, boolean z10, boolean z11) {
        this.f55496a = j10;
        this.f55497b = j11;
        this.f55498c = i11 == -1 ? 1 : i11;
        this.f55500e = i10;
        this.f55502g = z10;
        this.f55503h = z11;
        if (j10 == -1) {
            this.f55499d = -1L;
            this.f55501f = -9223372036854775807L;
        } else {
            this.f55499d = j10 - j11;
            this.f55501f = m(j10, j11, i10);
        }
    }
}