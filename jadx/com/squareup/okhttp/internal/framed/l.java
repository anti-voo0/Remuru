package com.squareup.okhttp.internal.framed;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Ping.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CountDownLatch f94958a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f94959b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f94960c = -1;

    l() {
    }

    void a() {
        if (this.f94960c == -1) {
            long j10 = this.f94959b;
            if (j10 != -1) {
                this.f94960c = j10 - 1;
                this.f94958a.countDown();
                return;
            }
        }
        throw new IllegalStateException();
    }

    void b() {
        if (this.f94960c != -1 || this.f94959b == -1) {
            throw new IllegalStateException();
        }
        this.f94960c = System.nanoTime();
        this.f94958a.countDown();
    }

    public long c() throws InterruptedException {
        this.f94958a.await();
        return this.f94960c - this.f94959b;
    }

    public long d(long j10, TimeUnit timeUnit) throws InterruptedException {
        if (this.f94958a.await(j10, timeUnit)) {
            return this.f94960c - this.f94959b;
        }
        return -2L;
    }

    void e() {
        if (this.f94959b != -1) {
            throw new IllegalStateException();
        }
        this.f94959b = System.nanoTime();
    }
}