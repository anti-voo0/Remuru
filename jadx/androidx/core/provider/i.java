package androidx.core.provider;

import android.os.Handler;
import android.os.Process;
import androidx.annotation.g0;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: RequestExecutor.java */
/* JADX INFO: loaded from: classes2.dex */
class i {

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f43347a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f43348b;

        /* JADX INFO: renamed from: androidx.core.provider.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RequestExecutor.java */
        private static class C0352a extends Thread {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final int f43349a;

            C0352a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f43349a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f43349a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f43347a = str;
            this.f43348b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C0352a(runnable, this.f43347a, this.f43348b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: RequestExecutor.java */
    static class b implements Executor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Handler f43350a;

        b(Handler handler) {
            handler.getClass();
            this.f43350a = handler;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            Handler handler = this.f43350a;
            runnable.getClass();
            if (handler.post(runnable)) {
                return;
            }
            throw new RejectedExecutionException(this.f43350a + " is shutting down");
        }
    }

    /* JADX INFO: compiled from: RequestExecutor.java */
    private static class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Callable<T> f43351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private androidx.core.util.e<T> f43352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Handler f43353c;

        /* JADX INFO: compiled from: RequestExecutor.java */
        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ androidx.core.util.e f43354a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ Object f43355b;

            a(androidx.core.util.e eVar, Object obj) {
                this.f43354a = eVar;
                this.f43355b = obj;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                this.f43354a.accept(this.f43355b);
            }
        }

        c(Handler handler, Callable<T> callable, androidx.core.util.e<T> eVar) {
            this.f43351a = callable;
            this.f43352b = eVar;
            this.f43353c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            T tCall;
            try {
                tCall = this.f43351a.call();
            } catch (Exception unused) {
                tCall = null;
            }
            this.f43353c.post(new a(this.f43352b, tCall));
        }
    }

    private i() {
    }

    static ThreadPoolExecutor a(String str, int i10, @g0(from = 0) int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    static Executor b(Handler handler) {
        return new b(handler);
    }

    static <T> void c(Executor executor, Callable<T> callable, androidx.core.util.e<T> eVar) {
        executor.execute(new c(androidx.core.provider.b.a(), callable, eVar));
    }

    static <T> T d(ExecutorService executorService, Callable<T> callable, @g0(from = 0) int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}