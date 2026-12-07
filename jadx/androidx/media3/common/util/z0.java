package androidx.media3.common.util;

import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;

/* JADX INFO: compiled from: SystemClock.java */
/* JADX INFO: loaded from: classes3.dex */
@h1
public class z0 implements k {
    protected z0() {
    }

    @Override // androidx.media3.common.util.k
    public long a() {
        return SystemClock.uptimeMillis();
    }

    @Override // androidx.media3.common.util.k
    public void b() {
    }

    @Override // androidx.media3.common.util.k
    public x c(Looper looper, @androidx.annotation.q0 Handler.Callback callback) {
        return new a1(new Handler(looper, callback));
    }

    @Override // androidx.media3.common.util.k
    public long currentTimeMillis() {
        return System.currentTimeMillis();
    }

    @Override // androidx.media3.common.util.k
    public long elapsedRealtime() {
        return SystemClock.elapsedRealtime();
    }

    @Override // androidx.media3.common.util.k
    public long nanoTime() {
        return System.nanoTime();
    }
}