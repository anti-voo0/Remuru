package androidx.camera.core.impl.utils.executor;

import androidx.annotation.o0;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: IoExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class g implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f4746b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f4747a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: IoExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f4748c = "CameraX-camerax_io_%d";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f4749a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName(String.format(Locale.US, "CameraX-camerax_io_%d", Integer.valueOf(this.f4749a.getAndIncrement())));
            return thread;
        }
    }

    g() {
    }

    static Executor a() {
        if (f4746b != null) {
            return f4746b;
        }
        synchronized (g.class) {
            try {
                if (f4746b == null) {
                    f4746b = new g();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4746b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@o0 Runnable runnable) {
        this.f4747a.execute(runnable);
    }
}