package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: MainThreadExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ScheduledExecutorService f4751a;

    private h() {
    }

    static ScheduledExecutorService a() {
        if (f4751a != null) {
            return f4751a;
        }
        synchronized (h.class) {
            try {
                if (f4751a == null) {
                    f4751a = new e(new Handler(Looper.getMainLooper()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4751a;
    }
}