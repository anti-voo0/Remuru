package androidx.media3.extractor.wav;

import androidx.media3.common.util.r1;
import androidx.media3.extractor.s0;
import androidx.media3.extractor.t0;

/* JADX INFO: compiled from: WavSeekMap.java */
/* JADX INFO: loaded from: classes3.dex */
final class e implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f57808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f57809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f57810c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f57811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f57812e;

    public e(c cVar, int i10, long j10, long j11) {
        this.f57808a = cVar;
        this.f57809b = i10;
        this.f57810c = j10;
        long j12 = (j11 - j10) / ((long) cVar.f57799e);
        this.f57811d = j12;
        this.f57812e = c(j12);
    }

    private long c(long j10) {
        return r1.l2(j10 * ((long) this.f57809b), 1000000L, this.f57808a.f57797c);
    }

    @Override // androidx.media3.extractor.s0
    public s0.a b(long j10) {
        long jY = r1.y((((long) this.f57808a.f57797c) * j10) / (((long) this.f57809b) * 1000000), 0L, this.f57811d - 1);
        long j11 = (((long) this.f57808a.f57799e) * jY) + this.f57810c;
        long jC = c(jY);
        t0 t0Var = new t0(jC, j11);
        if (jC >= j10 || jY == this.f57811d - 1) {
            return new s0.a(t0Var, t0Var);
        }
        long j12 = jY + 1;
        return new s0.a(t0Var, new t0(c(j12), (((long) this.f57808a.f57799e) * j12) + this.f57810c));
    }

    @Override // androidx.media3.extractor.s0
    public boolean d() {
        return true;
    }

    @Override // androidx.media3.extractor.s0
    public long k() {
        return this.f57812e;
    }
}