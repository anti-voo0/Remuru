package com.google.firebase.installations.remote;

import androidx.annotation.b0;
import com.google.firebase.installations.t;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: RequestLimiter.java */
/* JADX INFO: loaded from: classes5.dex */
class e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final long f89559d = TimeUnit.HOURS.toMillis(24);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final long f89560e = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final t f89561a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @b0("this")
    private long f89562b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @b0("this")
    private int f89563c;

    e(t tVar) {
        this.f89561a = tVar;
    }

    private synchronized long a(int i10) {
        if (c(i10)) {
            return (long) Math.min(Math.pow(2.0d, this.f89563c) + this.f89561a.e(), f89560e);
        }
        return f89559d;
    }

    private static boolean c(int i10) {
        if (i10 != 429) {
            return i10 >= 500 && i10 < 600;
        }
        return true;
    }

    private static boolean d(int i10) {
        return (i10 >= 200 && i10 < 300) || i10 == 401 || i10 == 404;
    }

    private synchronized void e() {
        this.f89563c = 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean b() {
        boolean z10;
        if (this.f89563c != 0) {
            z10 = this.f89561a.a() > this.f89562b;
        }
        return z10;
    }

    public synchronized void f(int i10) {
        if (d(i10)) {
            e();
            return;
        }
        this.f89563c++;
        this.f89562b = this.f89561a.a() + a(i10);
    }

    e() {
        this.f89561a = t.c();
    }
}