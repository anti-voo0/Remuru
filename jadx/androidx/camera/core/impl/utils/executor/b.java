package androidx.camera.core.impl.utils.executor;

import android.os.Process;
import androidx.annotation.o0;
import androidx.camera.core.impl.utils.executor.b;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: AudioExecutor.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements Executor {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Executor f4724b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ExecutorService f4725a = Executors.newFixedThreadPool(2, new a());

    /* JADX INFO: compiled from: AudioExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f4726c = "CameraX-camerax_audio_%d";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f4727a = new AtomicInteger(0);

        a() {
        }

        public static /* synthetic */ void a(Runnable runnable) {
            Process.setThreadPriority(-16);
            runnable.run();
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(final Runnable runnable) {
            Thread thread = new Thread(new Runnable() { // from class: androidx.camera.core.impl.utils.executor.a
                @Override // java.lang.Runnable
                public final void run() {
                    b.a.a(runnable);
                }
            });
            thread.setName(String.format(Locale.US, "CameraX-camerax_audio_%d", Integer.valueOf(this.f4727a.getAndIncrement())));
            return thread;
        }
    }

    static Executor a() {
        if (f4724b != null) {
            return f4724b;
        }
        synchronized (b.class) {
            try {
                if (f4724b == null) {
                    f4724b = new b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return f4724b;
    }

    @Override // java.util.concurrent.Executor
    public void execute(@o0 Runnable runnable) {
        this.f4725a.execute(runnable);
    }
}