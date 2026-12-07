package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.o0;

/* JADX INFO: compiled from: MainThreadAsyncHandler.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile Handler f4917a;

    private q() {
    }

    @o0
    public static Handler a() {
        if (f4917a != null) {
            return f4917a;
        }
        synchronized (q.class) {
            try {
                if (f4917a == null) {
                    f4917a = androidx.core.os.k.a(Looper.getMainLooper());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4917a;
    }
}