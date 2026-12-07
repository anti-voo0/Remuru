package com.google.firebase.crashlytics.internal.analytics;

import android.os.Bundle;
import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.firebase.crashlytics.internal.g;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BlockingAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes5.dex */
public class c implements b, a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    static final String f88400g = "_ae";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e f88401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f88402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TimeUnit f88403c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownLatch f88405e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Object f88404d = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f88406f = false;

    public c(@o0 e eVar, int i10, TimeUnit timeUnit) {
        this.f88401a = eVar;
        this.f88402b = i10;
        this.f88403c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.a
    public void a(@o0 String str, @q0 Bundle bundle) {
        synchronized (this.f88404d) {
            try {
                g.f().k("Logging event " + str + " to Firebase Analytics with params " + bundle);
                this.f88405e = new CountDownLatch(1);
                this.f88406f = false;
                this.f88401a.a(str, bundle);
                g.f().k("Awaiting app exception callback from Analytics...");
                try {
                    if (this.f88405e.await(this.f88402b, this.f88403c)) {
                        this.f88406f = true;
                        g.f().k("App exception callback received from Analytics listener.");
                    } else {
                        g.f().m("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                    }
                } catch (InterruptedException unused) {
                    g.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
                }
                this.f88405e = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    boolean b() {
        return this.f88406f;
    }

    @Override // com.google.firebase.crashlytics.internal.analytics.b
    public void onEvent(@o0 String str, @o0 Bundle bundle) {
        CountDownLatch countDownLatch = this.f88405e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}