package androidx.camera.core.impl.utils.executor;

import android.os.Handler;
import androidx.annotation.o0;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: CameraXExecutors.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private c() {
    }

    @o0
    public static Executor a() {
        return b.a();
    }

    @o0
    public static Executor b() {
        return d.a();
    }

    @o0
    public static Executor c() {
        return f.a();
    }

    @o0
    public static Executor d() {
        return g.a();
    }

    public static boolean e(@o0 Executor executor) {
        return executor instanceof i;
    }

    @o0
    public static ScheduledExecutorService f() {
        return h.a();
    }

    @o0
    public static ScheduledExecutorService g() {
        return e.b();
    }

    @o0
    public static ScheduledExecutorService h(@o0 Handler handler) {
        return new e(handler);
    }

    @o0
    public static Executor i(@o0 Executor executor) {
        return new i(executor);
    }
}