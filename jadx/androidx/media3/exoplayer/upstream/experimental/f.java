package androidx.media3.exoplayer.upstream.experimental;

import androidx.media3.common.util.h1;

/* JADX INFO: compiled from: ExponentialWeightedAverageStatistic.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class f implements b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final double f54212c = 0.9999d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final double f54213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f54214b;

    public f() {
        this(0.9999d);
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public void a(long j10, long j11) {
        long j12 = (8000000 * j10) / j11;
        if (this.f54214b == Long.MIN_VALUE) {
            this.f54214b = j12;
            return;
        }
        double dPow = Math.pow(this.f54213a, Math.sqrt(j10));
        this.f54214b = (long) (((1.0d - dPow) * j12) + (this.f54214b * dPow));
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public long b() {
        return this.f54214b;
    }

    @Override // androidx.media3.exoplayer.upstream.experimental.b
    public void reset() {
        this.f54214b = Long.MIN_VALUE;
    }

    public f(double d10) {
        this.f54213a = d10;
        this.f54214b = Long.MIN_VALUE;
    }
}