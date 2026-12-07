package androidx.camera.core.impl.utils.executor;

import androidx.annotation.o0;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: compiled from: HighPriorityExecutor.java */
/* JADX INFO: loaded from: classes.dex */
final class f implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f4742b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f4743a = Executors.newSingleThreadExecutor(new a());

    /* JADX INFO: compiled from: HighPriorityExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final String f4744b = "CameraX-camerax_high_priority";

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setPriority(10);
            thread.setName("CameraX-camerax_high_priority");
            return thread;
        }
    }

    f() {
    }

    static Executor a() {
        if (f4742b != null) {
            return f4742b;
        }
        synchronized (f.class) {
            try {
                if (f4742b == null) {
                    f4742b = new f();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4742b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@o0 Runnable runnable) {
        this.f4743a.execute(runnable);
    }
}