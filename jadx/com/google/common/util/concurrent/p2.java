package com.google.common.util.concurrent;

import com.google.common.util.concurrent.g2;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: SmoothRateLimiter.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
abstract class p2 extends g2 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    double f85057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    double f85058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    double f85059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f85060f;

    /* JADX INFO: compiled from: SmoothRateLimiter.java */
    static final class b extends p2 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final double f85061g;

        b(g2.a stopwatch, double maxBurstSeconds) {
            super(stopwatch);
            this.f85061g = maxBurstSeconds;
        }

        @Override // com.google.common.util.concurrent.p2
        double v() {
            return this.f85059e;
        }

        @Override // com.google.common.util.concurrent.p2
        void w(double permitsPerSecond, double stableIntervalMicros) {
            double d10 = this.f85058d;
            double d11 = this.f85061g * permitsPerSecond;
            this.f85058d = d11;
            if (d10 == Double.POSITIVE_INFINITY) {
                this.f85057c = d11;
            } else {
                this.f85057c = d10 != 0.0d ? (this.f85057c * d11) / d10 : 0.0d;
            }
        }

        @Override // com.google.common.util.concurrent.p2
        long y(double storedPermits, double permitsToTake) {
            return 0L;
        }
    }

    /* JADX INFO: compiled from: SmoothRateLimiter.java */
    static final class c extends p2 {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final long f85062g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private double f85063h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private double f85064i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private double f85065j;

        c(g2.a stopwatch, long warmupPeriod, TimeUnit timeUnit, double coldFactor) {
            super(stopwatch);
            this.f85062g = timeUnit.toMicros(warmupPeriod);
            this.f85065j = coldFactor;
        }

        private double z(double permits) {
            return (permits * this.f85063h) + this.f85059e;
        }

        @Override // com.google.common.util.concurrent.p2
        double v() {
            return this.f85062g / this.f85058d;
        }

        @Override // com.google.common.util.concurrent.p2
        void w(double permitsPerSecond, double stableIntervalMicros) {
            double d10 = this.f85058d;
            double d11 = this.f85065j * stableIntervalMicros;
            long j10 = this.f85062g;
            double d12 = (j10 * 0.5d) / stableIntervalMicros;
            this.f85064i = d12;
            double d13 = ((j10 * 2.0d) / (stableIntervalMicros + d11)) + d12;
            this.f85058d = d13;
            this.f85063h = (d11 - stableIntervalMicros) / (d13 - d12);
            if (d10 == Double.POSITIVE_INFINITY) {
                this.f85057c = 0.0d;
                return;
            }
            if (d10 != 0.0d) {
                d13 = (this.f85057c * d13) / d10;
            }
            this.f85057c = d13;
        }

        @Override // com.google.common.util.concurrent.p2
        long y(double storedPermits, double permitsToTake) {
            long jZ;
            double d10 = storedPermits - this.f85064i;
            if (d10 > 0.0d) {
                double dMin = Math.min(d10, permitsToTake);
                jZ = (long) (((z(d10) + z(d10 - dMin)) * dMin) / 2.0d);
                permitsToTake -= dMin;
            } else {
                jZ = 0;
            }
            return jZ + ((long) (this.f85059e * permitsToTake));
        }
    }

    @Override // com.google.common.util.concurrent.g2
    final double i() {
        return TimeUnit.SECONDS.toMicros(1L) / this.f85059e;
    }

    @Override // com.google.common.util.concurrent.g2
    final void j(double permitsPerSecond, long nowMicros) {
        x(nowMicros);
        double micros = TimeUnit.SECONDS.toMicros(1L) / permitsPerSecond;
        this.f85059e = micros;
        w(permitsPerSecond, micros);
    }

    @Override // com.google.common.util.concurrent.g2
    final long m(long nowMicros) {
        return this.f85060f;
    }

    @Override // com.google.common.util.concurrent.g2
    final long p(int requiredPermits, long nowMicros) {
        x(nowMicros);
        long j10 = this.f85060f;
        double d10 = requiredPermits;
        double dMin = Math.min(d10, this.f85057c);
        this.f85060f = com.google.common.math.h.x(this.f85060f, y(this.f85057c, dMin) + ((long) ((d10 - dMin) * this.f85059e)));
        this.f85057c -= dMin;
        return j10;
    }

    abstract double v();

    abstract void w(double permitsPerSecond, double stableIntervalMicros);

    void x(long nowMicros) {
        if (nowMicros > this.f85060f) {
            this.f85057c = Math.min(this.f85058d, this.f85057c + ((nowMicros - r0) / v()));
            this.f85060f = nowMicros;
        }
    }

    abstract long y(double storedPermits, double permitsToTake);

    private p2(g2.a stopwatch) {
        super(stopwatch);
        this.f85060f = 0L;
    }
}