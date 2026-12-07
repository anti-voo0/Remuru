package androidx.camera.core.impl.utils;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.o0;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Threads.java */
/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long f4924a = 30000;

    private x() {
    }

    public static /* synthetic */ void a(Runnable runnable, CountDownLatch countDownLatch) {
        try {
            runnable.run();
        } finally {
            countDownLatch.countDown();
        }
    }

    public static void b() {
        androidx.core.util.t.o(e(), "In application's main thread");
    }

    public static void c() {
        androidx.core.util.t.o(f(), "Not in application's main thread");
    }

    @o0
    private static Handler d() {
        return new Handler(Looper.getMainLooper());
    }

    public static boolean e() {
        return !f();
    }

    public static boolean f() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public static void g(@o0 Runnable runnable) {
        if (f()) {
            runnable.run();
        } else {
            androidx.core.util.t.o(d().post(runnable), "Unable to post to main thread");
        }
    }

    public static void h(@o0 final Runnable runnable) {
        if (f()) {
            runnable.run();
            return;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        androidx.core.util.t.o(d().post(new Runnable() { // from class: androidx.camera.core.impl.utils.w
            @Override // java.lang.Runnable
            public final void run() {
                x.a(runnable, countDownLatch);
            }
        }), "Unable to post to main thread");
        try {
            if (countDownLatch.await(30000L, TimeUnit.MILLISECONDS)) {
            } else {
                throw new IllegalStateException("Timeout to wait main thread execution");
            }
        } catch (InterruptedException e10) {
            throw new InterruptedRuntimeException(e10);
        }
    }
}