package androidx.media3.exoplayer.video;

import android.util.Range;

/* JADX INFO: compiled from: VideoFrameReleaseEarlyTimeForecaster.java */
/* JADX INFO: loaded from: classes3.dex */
class w {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final float f54993e = 0.2f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f54994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f54995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f54996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Range<Double> f54997d;

    public w(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        com.google.common.base.j0.d(f10 > 0.0f);
        Range<Double> range = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        this.f54997d = range;
        this.f54996c = ((Double) range.getUpper()).doubleValue();
        this.f54994a = -9223372036854775807L;
        this.f54995b = -9223372036854775807L;
    }

    private double a(long j10, long j11) {
        long j12 = this.f54994a;
        if (j12 != -9223372036854775807L) {
            if (this.f54995b != -9223372036854775807L && j10 != j12) {
                return (j11 - r4) / (j10 - j12);
            }
        }
        return ((Double) this.f54997d.getUpper()).doubleValue();
    }

    private void f(double d10) {
        this.f54996c = (d10 * 0.20000000298023224d) + (this.f54996c * 0.800000011920929d);
    }

    public void b(long j10, long j11) {
        com.google.common.base.j0.d(j10 != -9223372036854775807L);
        com.google.common.base.j0.d(j11 != -9223372036854775807L);
        f(((Double) this.f54997d.clamp(Double.valueOf(a(j10, j11)))).doubleValue());
        this.f54994a = j10;
        this.f54995b = j11;
    }

    public long c(long j10) {
        if (this.f54994a == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return (long) (((j10 - r0) * this.f54996c) + this.f54995b);
    }

    public void d() {
        this.f54996c = ((Double) this.f54997d.getUpper()).doubleValue();
        this.f54994a = -9223372036854775807L;
        this.f54995b = -9223372036854775807L;
    }

    public void e(@androidx.annotation.x(from = 0.0d, fromInclusive = false) float f10) {
        com.google.common.base.j0.d(f10 > 0.0f);
        this.f54997d = new Range<>(Double.valueOf(0.0d), Double.valueOf(1.0d / ((double) f10)));
        d();
    }
}