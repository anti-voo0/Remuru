package androidx.arch.core.executor;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.annotation.x0;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: DefaultTaskExecutor.java */
/* JADX INFO: loaded from: classes.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class d extends e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f3113a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f3114b = Executors.newFixedThreadPool(4, new a());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private volatile Handler f3115c;

    /* JADX INFO: compiled from: DefaultTaskExecutor.java */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final String f3116c = "arch_disk_io_";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AtomicInteger f3117a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f3117a.getAndIncrement());
            return thread;
        }
    }

    /* JADX INFO: compiled from: DefaultTaskExecutor.java */
    @x0(28)
    private static class b {
        private b() {
        }

        @o0
        public static Handler a(@o0 Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    @o0
    private static Handler e(@o0 Looper looper) {
        if (Build.VERSION.SDK_INT >= 28) {
            return b.a(looper);
        }
        try {
            return (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(looper, null, Boolean.TRUE);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException unused) {
            return new Handler(looper);
        } catch (InvocationTargetException unused2) {
            return new Handler(looper);
        }
    }

    @Override // androidx.arch.core.executor.e
    public void a(@o0 Runnable runnable) {
        this.f3114b.execute(runnable);
    }

    @Override // androidx.arch.core.executor.e
    public boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // androidx.arch.core.executor.e
    public void d(@o0 Runnable runnable) {
        if (this.f3115c == null) {
            synchronized (this.f3113a) {
                try {
                    if (this.f3115c == null) {
                        this.f3115c = e(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        this.f3115c.post(runnable);
    }
}