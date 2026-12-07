package com.google.common.util.concurrent;

import f7.h;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.AbstractOwnableSynchronizer;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: compiled from: InterruptibleTask.java */
/* JADX INFO: loaded from: classes4.dex */
@f7.h(h.a.FULL)
@o0
@com.google.common.annotations.b(emulated = true)
abstract class p1<T> extends AtomicReference<Runnable> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Runnable f85053a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Runnable f85054b = new c();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f85055c = 1000;

    /* JADX INFO: compiled from: InterruptibleTask.java */
    @com.google.common.annotations.e
    static final class b extends AbstractOwnableSynchronizer implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final p1<?> f85056a;

        static void a(b bVar, Thread thread) {
            bVar.setExclusiveOwnerThread(thread);
        }

        private void c(Thread thread) {
            setExclusiveOwnerThread(thread);
        }

        @com.google.common.annotations.e
        @tb.a
        Thread b() {
            return getExclusiveOwnerThread();
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        public String toString() {
            return this.f85056a.toString();
        }

        private b(p1<?> task) {
            this.f85056a = task;
        }
    }

    /* JADX INFO: compiled from: InterruptibleTask.java */
    private static final class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
        }

        c(a aVar) {
        }
    }

    p1() {
    }

    private void g(Thread currentThread) {
        Runnable runnable = get();
        b bVar = null;
        boolean z10 = false;
        int i10 = 0;
        while (true) {
            boolean z11 = runnable instanceof b;
            if (!z11 && runnable != f85054b) {
                break;
            }
            if (z11) {
                bVar = (b) runnable;
            }
            i10++;
            if (i10 > 1000) {
                Runnable runnable2 = f85054b;
                if (runnable == runnable2 || compareAndSet(runnable, runnable2)) {
                    z10 = Thread.interrupted() || z10;
                    LockSupport.park(bVar);
                }
            } else {
                Thread.yield();
            }
            runnable = get();
        }
        if (z10) {
            currentThread.interrupt();
        }
    }

    abstract void a(Throwable error);

    abstract void b(@d2 T result);

    final void c() {
        Runnable runnable = get();
        if (runnable instanceof Thread) {
            b bVar = new b();
            b.a(bVar, Thread.currentThread());
            if (compareAndSet(runnable, bVar)) {
                try {
                    ((Thread) runnable).interrupt();
                } finally {
                    if (getAndSet(f85053a) == f85054b) {
                        LockSupport.unpark((Thread) runnable);
                    }
                }
            }
        }
    }

    abstract boolean d();

    @d2
    abstract T e() throws Exception;

    abstract String f();

    @Override // java.lang.Runnable
    public final void run() {
        Thread threadCurrentThread = Thread.currentThread();
        T tE = null;
        if (compareAndSet(null, threadCurrentThread)) {
            boolean zD = d();
            if (!zD) {
                try {
                    tE = e();
                } catch (Throwable th) {
                    try {
                        f2.b(th);
                        if (!compareAndSet(threadCurrentThread, f85053a)) {
                            g(threadCurrentThread);
                        }
                        if (zD) {
                            return;
                        }
                        a(th);
                        return;
                    } finally {
                        if (!compareAndSet(threadCurrentThread, f85053a)) {
                            g(threadCurrentThread);
                        }
                        if (!zD) {
                            b(null);
                        }
                    }
                }
            }
        }
    }

    @Override // java.util.concurrent.atomic.AtomicReference
    public final String toString() {
        String str;
        Runnable runnable = get();
        if (runnable == f85053a) {
            str = "running=[DONE]";
        } else if (runnable instanceof b) {
            str = "running=[INTERRUPTED]";
        } else if (runnable instanceof Thread) {
            str = "running=[RUNNING ON " + ((Thread) runnable).getName() + "]";
        } else {
            str = "running=[NOT STARTED YET]";
        }
        StringBuilder sbA = androidx.camera.core.processing.util.e.a(str, ", ");
        sbA.append(f());
        return sbA.toString();
    }
}