package com.google.common.util.concurrent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: DirectExecutorService.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
final class n0 extends l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f85034a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @z5.a("lock")
    private int f85035b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.a("lock")
    private boolean f85036c = false;

    n0() {
    }

    private void a() {
        synchronized (this.f85034a) {
            try {
                int i10 = this.f85035b - 1;
                this.f85035b = i10;
                if (i10 == 0) {
                    this.f85034a.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b() {
        synchronized (this.f85034a) {
            try {
                if (this.f85036c) {
                    throw new RejectedExecutionException("Executor already shutdown");
                }
                this.f85035b++;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long timeout, TimeUnit unit) throws InterruptedException {
        long nanos = unit.toNanos(timeout);
        synchronized (this.f85034a) {
            while (true) {
                try {
                    if (this.f85036c && this.f85035b == 0) {
                        return true;
                    }
                    if (nanos <= 0) {
                        return false;
                    }
                    long jNanoTime = System.nanoTime();
                    TimeUnit.NANOSECONDS.timedWait(this.f85034a, nanos);
                    nanos -= System.nanoTime() - jNanoTime;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable command) {
        b();
        try {
            command.run();
        } finally {
            a();
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        boolean z10;
        synchronized (this.f85034a) {
            z10 = this.f85036c;
        }
        return z10;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        boolean z10;
        synchronized (this.f85034a) {
            try {
                z10 = this.f85036c && this.f85035b == 0;
            } finally {
            }
        }
        return z10;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        synchronized (this.f85034a) {
            try {
                this.f85036c = true;
                if (this.f85035b == 0) {
                    this.f85034a.notifyAll();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public List<Runnable> shutdownNow() {
        shutdown();
        return Collections.EMPTY_LIST;
    }
}