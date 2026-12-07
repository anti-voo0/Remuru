package androidx.camera.core.impl.utils;

import androidx.annotation.o0;

/* JADX INFO: compiled from: LongRational.java */
/* JADX INFO: loaded from: classes.dex */
final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f4915a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f4916b;

    p(long j10, long j11) {
        this.f4915a = j10;
        this.f4916b = j11;
    }

    long a() {
        return this.f4916b;
    }

    long b() {
        return this.f4915a;
    }

    double c() {
        return this.f4915a / this.f4916b;
    }

    @o0
    public String toString() {
        return this.f4915a + "/" + this.f4916b;
    }

    p(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}