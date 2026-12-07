package androidx.work.impl;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.c1;

/* JADX INFO: compiled from: DefaultRunnableScheduler.java */
/* JADX INFO: loaded from: classes3.dex */
@androidx.annotation.c1({c1.a.LIBRARY_GROUP})
public class e implements androidx.work.t0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Handler f65314a = androidx.core.os.k.a(Looper.getMainLooper());

    @Override // androidx.work.t0
    public void a(@androidx.annotation.o0 Runnable runnable) {
        this.f65314a.removeCallbacks(runnable);
    }

    @Override // androidx.work.t0
    public void b(long delayInMillis, @androidx.annotation.o0 Runnable runnable) {
        this.f65314a.postDelayed(runnable, delayInMillis);
    }

    @androidx.annotation.o0
    public Handler c() {
        return this.f65314a;
    }
}