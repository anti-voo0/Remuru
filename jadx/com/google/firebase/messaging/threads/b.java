package com.google.firebase.messaging.threads;

import android.annotation.SuppressLint;
import androidx.annotation.o0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import y5.d;

/* JADX INFO: compiled from: PoolableExecutors.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final com.google.firebase.messaging.threads.a f90058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile com.google.firebase.messaging.threads.a f90059b;

    /* JADX INFO: renamed from: com.google.firebase.messaging.threads.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PoolableExecutors.java */
    private static class C0967b implements com.google.firebase.messaging.threads.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final long f90060a = 60;

        private C0967b() {
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public ScheduledExecutorService a(int i10, c cVar) {
            return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(i10));
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService b(int i10, ThreadFactory threadFactory, c cVar) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(i10, i10, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactory);
            threadPoolExecutor.allowCoreThreadTimeOut(true);
            return Executors.unconfigurableExecutorService(threadPoolExecutor);
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        public ExecutorService c(int i10, c cVar) {
            return b(i10, Executors.defaultThreadFactory(), cVar);
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        public ExecutorService d(ThreadFactory threadFactory, c cVar) {
            return b(1, threadFactory, cVar);
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService e(c cVar) {
            return Executors.unconfigurableExecutorService(Executors.newCachedThreadPool());
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public ScheduledExecutorService f(int i10, ThreadFactory threadFactory, c cVar) {
            return Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(i10, threadFactory));
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        public ExecutorService g(c cVar) {
            return c(1, cVar);
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public Future<?> h(@d String str, @d String str2, c cVar, Runnable runnable) {
            FutureTask futureTask = new FutureTask(runnable, null);
            new Thread(futureTask, str2).start();
            return futureTask;
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public void i(@d String str, @d String str2, c cVar, Runnable runnable) {
            new Thread(runnable, str2).start();
        }

        @Override // com.google.firebase.messaging.threads.a
        @o0
        @SuppressLint({"ThreadPoolCreation"})
        public ExecutorService j(ThreadFactory threadFactory, c cVar) {
            return Executors.unconfigurableExecutorService(Executors.newCachedThreadPool(threadFactory));
        }

        C0967b(a aVar) {
        }
    }

    static {
        C0967b c0967b = new C0967b();
        f90058a = c0967b;
        f90059b = c0967b;
    }

    private b() {
    }

    public static com.google.firebase.messaging.threads.a a() {
        return f90059b;
    }

    static void b(com.google.firebase.messaging.threads.a aVar) {
        if (f90059b != f90058a) {
            throw new IllegalStateException("Trying to install an ExecutorFactory twice!");
        }
        f90059b = aVar;
    }
}