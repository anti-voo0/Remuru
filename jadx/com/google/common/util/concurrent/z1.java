package com.google.common.util.concurrent;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: Monitor.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class z1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f85195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ReentrantLock f85196b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @z5.a("lock")
    @tb.a
    private a f85197c;

    /* JADX INFO: compiled from: Monitor.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @f7.m
        final z1 f85198a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Condition f85199b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @z5.a("monitor.lock")
        int f85200c = 0;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @z5.a("monitor.lock")
        @tb.a
        a f85201d;

        protected a(z1 monitor) {
            com.google.common.base.j0.F(monitor, "monitor");
            this.f85198a = monitor;
            this.f85199b = monitor.f85196b.newCondition();
        }

        public abstract boolean a();
    }

    public z1() {
        this(false);
    }

    @z5.a("lock")
    private boolean C(a guard) {
        try {
            return guard.a();
        } catch (Throwable th) {
            F();
            throw th;
        }
    }

    private static long E(long startTime, long timeoutNanos) {
        if (timeoutNanos <= 0) {
            return 0L;
        }
        return timeoutNanos - (System.nanoTime() - startTime);
    }

    @z5.a("lock")
    private void F() {
        for (a aVar = this.f85197c; aVar != null; aVar = aVar.f85201d) {
            aVar.f85199b.signalAll();
        }
    }

    @z5.a("lock")
    private void G() {
        for (a aVar = this.f85197c; aVar != null; aVar = aVar.f85201d) {
            if (C(aVar)) {
                aVar.f85199b.signal();
                return;
            }
        }
    }

    private static long H(long time, TimeUnit unit) {
        return com.google.common.primitives.n.g(unit.toNanos(time), 0L, 6917529027641081853L);
    }

    @z5.a("lock")
    private void b(a guard, boolean signalBeforeWaiting) throws InterruptedException {
        if (signalBeforeWaiting) {
            G();
        }
        e(guard);
        do {
            try {
                guard.f85199b.await();
            } finally {
                f(guard);
            }
        } while (!guard.a());
    }

    @z5.a("lock")
    private boolean c(a guard, long nanos, boolean signalBeforeWaiting) throws InterruptedException {
        boolean z10 = true;
        while (nanos > 0) {
            if (z10) {
                if (signalBeforeWaiting) {
                    try {
                        G();
                    } catch (Throwable th) {
                        if (!z10) {
                            f(guard);
                        }
                        throw th;
                    }
                }
                e(guard);
                z10 = false;
            }
            nanos = guard.f85199b.awaitNanos(nanos);
            if (guard.a()) {
                if (!z10) {
                    f(guard);
                }
                return true;
            }
        }
        if (!z10) {
            f(guard);
        }
        return false;
    }

    @z5.a("lock")
    private void d(a guard, boolean signalBeforeWaiting) {
        if (signalBeforeWaiting) {
            G();
        }
        e(guard);
        do {
            try {
                guard.f85199b.awaitUninterruptibly();
            } finally {
                f(guard);
            }
        } while (!guard.a());
    }

    @z5.a("lock")
    private void e(a guard) {
        int i10 = guard.f85200c;
        guard.f85200c = i10 + 1;
        if (i10 == 0) {
            guard.f85201d = this.f85197c;
            this.f85197c = guard;
        }
    }

    @z5.a("lock")
    private void f(a guard) {
        int i10 = guard.f85200c - 1;
        guard.f85200c = i10;
        if (i10 == 0) {
            a aVar = this.f85197c;
            a aVar2 = null;
            while (aVar != guard) {
                aVar2 = aVar;
                aVar = aVar.f85201d;
            }
            if (aVar2 == null) {
                this.f85197c = aVar.f85201d;
            } else {
                aVar2.f85201d = aVar.f85201d;
            }
            aVar.f85201d = null;
        }
    }

    private static long y(long timeoutNanos) {
        if (timeoutNanos <= 0) {
            return 0L;
        }
        long jNanoTime = System.nanoTime();
        if (jNanoTime == 0) {
            return 1L;
        }
        return jNanoTime;
    }

    public boolean A() {
        return this.f85196b.isLocked();
    }

    public boolean B() {
        return this.f85196b.isHeldByCurrentThread();
    }

    public void D() {
        ReentrantLock reentrantLock = this.f85196b;
        try {
            if (reentrantLock.getHoldCount() == 1) {
                G();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean I() {
        return this.f85196b.tryLock();
    }

    public boolean J(a guard) {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        if (!reentrantLock.tryLock()) {
            return false;
        }
        try {
            boolean zA = guard.a();
            if (!zA) {
            }
            return zA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void K(a guard) throws InterruptedException {
        if (guard.f85198a != this || !this.f85196b.isHeldByCurrentThread()) {
            throw new IllegalMonitorStateException();
        }
        if (guard.a()) {
            return;
        }
        b(guard, true);
    }

    public boolean L(a guard, long time, TimeUnit unit) throws InterruptedException {
        long jH = H(time, unit);
        if (guard.f85198a != this || !this.f85196b.isHeldByCurrentThread()) {
            throw new IllegalMonitorStateException();
        }
        if (guard.a()) {
            return true;
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        return c(guard, jH, true);
    }

    public void M(a guard) {
        if (guard.f85198a != this || !this.f85196b.isHeldByCurrentThread()) {
            throw new IllegalMonitorStateException();
        }
        if (guard.a()) {
            return;
        }
        d(guard, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean N(a guard, long time, TimeUnit unit) throws Throwable {
        long jH = H(time, unit);
        if (guard.f85198a != this || !this.f85196b.isHeldByCurrentThread()) {
            throw new IllegalMonitorStateException();
        }
        boolean z10 = true;
        if (guard.a()) {
            return true;
        }
        long jY = y(jH);
        boolean zInterrupted = Thread.interrupted();
        long jE = jH;
        boolean z11 = true;
        while (true) {
            try {
                try {
                    boolean zC = c(guard, jE, z11);
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    return zC;
                } catch (Throwable th) {
                    th = th;
                    if (z10) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (InterruptedException unused) {
                if (guard.a()) {
                    Thread.currentThread().interrupt();
                    return true;
                }
                jE = E(jY, jH);
                z11 = false;
                zInterrupted = true;
            } catch (Throwable th2) {
                th = th2;
                z10 = zInterrupted;
                if (z10) {
                }
                throw th;
            }
        }
    }

    public void g() {
        this.f85196b.lock();
    }

    public boolean h(long time, TimeUnit unit) throws Throwable {
        boolean zTryLock;
        long jH = H(time, unit);
        ReentrantLock reentrantLock = this.f85196b;
        boolean z10 = true;
        if (!this.f85195a && reentrantLock.tryLock()) {
            return true;
        }
        boolean zInterrupted = Thread.interrupted();
        try {
            long jNanoTime = System.nanoTime();
            long jE = jH;
            while (true) {
                try {
                    try {
                        zTryLock = reentrantLock.tryLock(jE, TimeUnit.NANOSECONDS);
                        break;
                    } catch (Throwable th) {
                        th = th;
                        if (z10) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (InterruptedException unused) {
                    jE = E(jNanoTime, jH);
                    zInterrupted = true;
                }
            }
            if (zInterrupted) {
                Thread.currentThread().interrupt();
            }
            return zTryLock;
        } catch (Throwable th2) {
            th = th2;
            z10 = zInterrupted;
        }
    }

    public boolean i(a guard) {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        reentrantLock.lock();
        try {
            boolean zA = guard.a();
            if (!zA) {
            }
            return zA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean j(a guard, long time, TimeUnit unit) {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        if (!h(time, unit)) {
            return false;
        }
        try {
            boolean zA = guard.a();
            if (!zA) {
            }
            return zA;
        } finally {
            this.f85196b.unlock();
        }
    }

    public boolean k(a guard) throws InterruptedException {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        reentrantLock.lockInterruptibly();
        try {
            boolean zA = guard.a();
            if (!zA) {
            }
            return zA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public boolean l(a guard, long time, TimeUnit unit) throws InterruptedException {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        if (!reentrantLock.tryLock(time, unit)) {
            return false;
        }
        try {
            boolean zA = guard.a();
            if (!zA) {
            }
            return zA;
        } finally {
            reentrantLock.unlock();
        }
    }

    public void m() throws InterruptedException {
        this.f85196b.lockInterruptibly();
    }

    public boolean n(long time, TimeUnit unit) throws InterruptedException {
        return this.f85196b.tryLock(time, unit);
    }

    public void o(a guard) throws InterruptedException {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        boolean zIsHeldByCurrentThread = reentrantLock.isHeldByCurrentThread();
        reentrantLock.lockInterruptibly();
        try {
            if (guard.a()) {
                return;
            }
            b(guard, zIsHeldByCurrentThread);
        } catch (Throwable th) {
            D();
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean p(a guard, long time, TimeUnit unit) throws InterruptedException {
        long jY;
        long jH = H(time, unit);
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        boolean zIsHeldByCurrentThread = reentrantLock.isHeldByCurrentThread();
        boolean z10 = false;
        if (this.f85195a) {
            jY = y(jH);
            if (!reentrantLock.tryLock(time, unit)) {
                return false;
            }
        } else {
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            if (reentrantLock.tryLock()) {
                jY = 0;
            }
        }
        try {
            if (guard.a()) {
                z10 = true;
            } else {
                if (jY != 0) {
                    jH = E(jY, jH);
                }
                if (c(guard, jH, zIsHeldByCurrentThread)) {
                }
            }
            if (!z10) {
            }
            return z10;
        } catch (Throwable th) {
            if (!zIsHeldByCurrentThread) {
                try {
                    G();
                } finally {
                    reentrantLock.unlock();
                }
            }
            throw th;
        }
    }

    public void q(a guard) {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        boolean zIsHeldByCurrentThread = reentrantLock.isHeldByCurrentThread();
        reentrantLock.lock();
        try {
            if (guard.a()) {
                return;
            }
            d(guard, zIsHeldByCurrentThread);
        } catch (Throwable th) {
            D();
            throw th;
        }
    }

    public boolean r(a guard, long time, TimeUnit unit) throws Throwable {
        long jY;
        long jE;
        long jH = H(time, unit);
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        ReentrantLock reentrantLock = this.f85196b;
        boolean zIsHeldByCurrentThread = reentrantLock.isHeldByCurrentThread();
        boolean zInterrupted = Thread.interrupted();
        try {
            boolean zC = true;
            if (this.f85195a || !reentrantLock.tryLock()) {
                jY = y(jH);
                long jE2 = jH;
                while (true) {
                    try {
                        try {
                            break;
                        } catch (Throwable th) {
                            th = th;
                            zInterrupted = true;
                            if (zInterrupted) {
                                Thread.currentThread().interrupt();
                            }
                            throw th;
                        }
                    } catch (InterruptedException unused) {
                        jE2 = E(jY, jH);
                        zInterrupted = true;
                    }
                }
                if (!reentrantLock.tryLock(jE2, TimeUnit.NANOSECONDS)) {
                    if (zInterrupted) {
                        Thread.currentThread().interrupt();
                    }
                    return false;
                }
            } else {
                jY = 0;
            }
            while (!guard.a()) {
                try {
                    if (jY == 0) {
                        jY = y(jH);
                        jE = jH;
                    } else {
                        jE = E(jY, jH);
                    }
                    zC = c(guard, jE, zIsHeldByCurrentThread);
                } catch (InterruptedException unused2) {
                    zIsHeldByCurrentThread = false;
                    zInterrupted = zC;
                } catch (Throwable th2) {
                    reentrantLock.unlock();
                    throw th2;
                }
            }
            if (!zC) {
                reentrantLock.unlock();
            }
            if (zInterrupted) {
                Thread.currentThread().interrupt();
            }
            return zC;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public int s() {
        return this.f85196b.getHoldCount();
    }

    public int t() {
        return this.f85196b.getQueueLength();
    }

    public int u(a guard) {
        if (guard.f85198a != this) {
            throw new IllegalMonitorStateException();
        }
        this.f85196b.lock();
        try {
            return guard.f85200c;
        } finally {
            this.f85196b.unlock();
        }
    }

    public boolean v(Thread thread) {
        return this.f85196b.hasQueuedThread(thread);
    }

    public boolean w() {
        return this.f85196b.hasQueuedThreads();
    }

    public boolean x(a guard) {
        return u(guard) > 0;
    }

    public boolean z() {
        return this.f85195a;
    }

    public z1(boolean fair) {
        this.f85197c = null;
        this.f85195a = fair;
        this.f85196b = new ReentrantLock(fair);
    }
}