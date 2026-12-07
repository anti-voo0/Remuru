package com.google.firebase.crashlytics.internal.common;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
/* JADX INFO: loaded from: classes5.dex */
public class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f88519a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Task<Void> f88520b = Tasks.forResult(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f88521c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ThreadLocal<Boolean> f88522d = new ThreadLocal<>();

    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            p.this.f88522d.set(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class b implements Callable<Void> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Runnable f88524a;

        b(Runnable runnable) {
            this.f88524a = runnable;
        }

        public Void a() throws Exception {
            this.f88524a.run();
            return null;
        }

        @Override // java.util.concurrent.Callable
        public /* bridge */ /* synthetic */ Void call() throws Exception {
            a();
            return null;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class c<T> implements Continuation<Void, T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Callable f88526a;

        c(Callable callable) {
            this.f88526a = callable;
        }

        @Override // com.google.android.gms.tasks.Continuation
        public T then(@androidx.annotation.o0 Task<Void> task) throws Exception {
            return (T) this.f88526a.call();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: CrashlyticsBackgroundWorker.java */
    class d<T> implements Continuation<T, Void> {
        d() {
        }

        public Void a(@androidx.annotation.o0 Task<T> task) throws Exception {
            return null;
        }

        @Override // com.google.android.gms.tasks.Continuation
        public /* bridge */ /* synthetic */ Void then(@androidx.annotation.o0 Task task) throws Exception {
            return null;
        }
    }

    public p(Executor executor) {
        this.f88519a = executor;
        executor.execute(new a());
    }

    private <T> Task<Void> d(Task<T> task) {
        return task.continueWith(this.f88519a, new d());
    }

    private boolean e() {
        return Boolean.TRUE.equals(this.f88522d.get());
    }

    private <T> Continuation<Void, T> f(Callable<T> callable) {
        return new c(callable);
    }

    public void b() {
        if (!e()) {
            throw new IllegalStateException("Not running on background worker thread as intended.");
        }
    }

    public Executor c() {
        return this.f88519a;
    }

    Task<Void> g(Runnable runnable) {
        return h(new b(runnable));
    }

    public <T> Task<T> h(Callable<T> callable) {
        Task<T> taskContinueWith;
        synchronized (this.f88521c) {
            taskContinueWith = this.f88520b.continueWith(this.f88519a, new c(callable));
            this.f88520b = d(taskContinueWith);
        }
        return taskContinueWith;
    }

    public <T> Task<T> i(Callable<Task<T>> callable) {
        Task<T> taskContinueWithTask;
        synchronized (this.f88521c) {
            taskContinueWithTask = this.f88520b.continueWithTask(this.f88519a, new c(callable));
            this.f88520b = d(taskContinueWithTask);
        }
        return taskContinueWithTask;
    }
}