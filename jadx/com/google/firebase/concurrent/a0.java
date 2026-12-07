package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.Semaphore;

/* JADX INFO: compiled from: LimitedConcurrencyExecutor.java */
/* JADX INFO: loaded from: classes5.dex */
class a0 implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f88297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Semaphore f88298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinkedBlockingQueue<Runnable> f88299c = new LinkedBlockingQueue<>();

    a0(Executor executor, int i10) {
        com.google.firebase.components.z.a(i10 > 0, "concurrency must be positive.");
        this.f88297a = executor;
        this.f88298b = new Semaphore(i10, true);
    }

    public static /* synthetic */ void a(a0 a0Var, Runnable runnable) {
        a0Var.getClass();
        try {
            runnable.run();
        } finally {
            a0Var.f88298b.release();
            a0Var.c();
        }
    }

    private Runnable b(Runnable runnable) {
        return new z(this, runnable);
    }

    private void c() {
        while (this.f88298b.tryAcquire()) {
            Runnable runnablePoll = this.f88299c.poll();
            if (runnablePoll == null) {
                this.f88298b.release();
                return;
            }
            this.f88297a.execute(new z(this, runnablePoll));
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.f88299c.offer(runnable);
        c();
    }
}