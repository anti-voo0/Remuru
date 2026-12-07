package androidx.media3.common.util;

import android.os.SystemClock;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: TimestampAdjuster.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public final class c1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f48855e = Long.MAX_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final long f48856f = 9223372036854775806L;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final long f48857g = 8589934592L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private long f48858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private long f48859b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @androidx.annotation.b0("this")
    private long f48860c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Long> f48861d = new ThreadLocal<>();

    public c1(long j10) {
        i(j10);
    }

    public static long h(long j10) {
        return r1.l2(j10, 1000000L, 90000L);
    }

    public static long k(long j10) {
        return r1.l2(j10, 90000L, 1000000L);
    }

    public static long l(long j10) {
        return k(j10) % f48857g;
    }

    public synchronized long a(long j10) {
        if (j10 == androidx.media3.common.z.f49203b) {
            return androidx.media3.common.z.f49203b;
        }
        try {
            if (!g()) {
                long jLongValue = this.f48858a;
                if (jLongValue == f48856f) {
                    Long l10 = this.f48861d.get();
                    l10.getClass();
                    jLongValue = l10.longValue();
                }
                this.f48859b = jLongValue - j10;
                notifyAll();
            }
            this.f48860c = j10;
            return j10 + this.f48859b;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long b(long j10) {
        if (j10 == androidx.media3.common.z.f49203b) {
            return androidx.media3.common.z.f49203b;
        }
        try {
            long j11 = this.f48860c;
            if (j11 != androidx.media3.common.z.f49203b) {
                long jK = k(j11);
                long j12 = (4294967296L + jK) / f48857g;
                long j13 = ((j12 - 1) * f48857g) + j10;
                long j14 = (j12 * f48857g) + j10;
                j10 = Math.abs(j13 - jK) < Math.abs(j14 - jK) ? j13 : j14;
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long c(long j10) {
        if (j10 == androidx.media3.common.z.f49203b) {
            return androidx.media3.common.z.f49203b;
        }
        try {
            long j11 = this.f48860c;
            if (j11 != androidx.media3.common.z.f49203b) {
                long jK = k(j11);
                long j12 = jK / f48857g;
                long j13 = (j12 * f48857g) + j10;
                j10 = j13 >= jK ? j13 : ((j12 + 1) * f48857g) + j10;
            }
            return a(h(j10));
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized long d() {
        long j10;
        j10 = this.f48858a;
        if (j10 == Long.MAX_VALUE || j10 == f48856f) {
            j10 = androidx.media3.common.z.f49203b;
        }
        return j10;
    }

    public synchronized long e() {
        long j10;
        try {
            j10 = this.f48860c;
        } catch (Throwable th) {
            throw th;
        }
        return j10 != androidx.media3.common.z.f49203b ? j10 + this.f48859b : d();
    }

    public synchronized long f() {
        return this.f48859b;
    }

    public synchronized boolean g() {
        return this.f48859b != androidx.media3.common.z.f49203b;
    }

    public synchronized void i(long j10) {
        this.f48858a = j10;
        this.f48859b = j10 == Long.MAX_VALUE ? 0L : -9223372036854775807L;
        this.f48860c = androidx.media3.common.z.f49203b;
    }

    public synchronized void j(boolean z10, long j10, long j11) throws InterruptedException, TimeoutException {
        try {
            com.google.common.base.j0.g0(this.f48858a == f48856f);
            if (g()) {
                return;
            }
            if (z10) {
                this.f48861d.set(Long.valueOf(j10));
            } else {
                long jElapsedRealtime = 0;
                long j12 = j11;
                while (!g()) {
                    if (j11 == 0) {
                        wait();
                    } else {
                        com.google.common.base.j0.g0(j12 > 0);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        wait(j12);
                        jElapsedRealtime += SystemClock.elapsedRealtime() - jElapsedRealtime2;
                        if (jElapsedRealtime >= j11 && !g()) {
                            throw new TimeoutException("TimestampAdjuster failed to initialize in " + j11 + " milliseconds");
                        }
                        j12 = j11 - jElapsedRealtime;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}