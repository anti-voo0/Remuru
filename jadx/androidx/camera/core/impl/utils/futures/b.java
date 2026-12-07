package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import com.google.common.util.concurrent.t1;
import java.lang.reflect.UndeclaredThrowableException;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: ChainingListenableFuture.java */
/* JADX INFO: loaded from: classes.dex */
class b<I, O> extends d<O> implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @q0
    private androidx.camera.core.impl.utils.futures.a<? super I, ? extends O> f4763c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final BlockingQueue<Boolean> f4764d = new LinkedBlockingQueue(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CountDownLatch f4765e = new CountDownLatch(1);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @q0
    private t1<? extends I> f4766f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @q0
    volatile t1<? extends O> f4767g;

    /* JADX INFO: compiled from: ChainingListenableFuture.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t1 f4768a;

        a(t1 t1Var) {
            this.f4768a = t1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    try {
                        b.this.c(n.m(this.f4768a));
                    } catch (CancellationException unused) {
                        b.this.cancel(false);
                    }
                    b.this.f4767g = null;
                } catch (ExecutionException e10) {
                    b.this.d(e10.getCause());
                    b.this.f4767g = null;
                }
            } catch (Throwable th) {
                b.this.f4767g = null;
                throw th;
            }
        }
    }

    b(@o0 androidx.camera.core.impl.utils.futures.a<? super I, ? extends O> aVar, @o0 t1<? extends I> t1Var) {
        aVar.getClass();
        this.f4763c = aVar;
        t1Var.getClass();
        this.f4766f = t1Var;
    }

    private void g(@q0 Future<?> future, boolean z10) {
        if (future != null) {
            future.cancel(z10);
        }
    }

    private <E> void h(@o0 BlockingQueue<E> blockingQueue, @o0 E e10) {
        boolean z10 = false;
        while (true) {
            try {
                blockingQueue.put(e10);
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    private <E> E i(@o0 BlockingQueue<E> blockingQueue) {
        E eTake;
        boolean z10 = false;
        while (true) {
            try {
                eTake = blockingQueue.take();
                break;
            } catch (InterruptedException unused) {
                z10 = true;
            } catch (Throwable th) {
                if (z10) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
        return eTake;
    }

    @Override // androidx.camera.core.impl.utils.futures.d, java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        if (!super.cancel(z10)) {
            return false;
        }
        h(this.f4764d, Boolean.valueOf(z10));
        g(this.f4766f, z10);
        g(this.f4767g, z10);
        return true;
    }

    @Override // androidx.camera.core.impl.utils.futures.d, java.util.concurrent.Future
    @q0
    public O get() throws ExecutionException, InterruptedException {
        if (!isDone()) {
            t1<? extends I> t1Var = this.f4766f;
            if (t1Var != null) {
                t1Var.get();
            }
            this.f4765e.await();
            t1<? extends O> t1Var2 = this.f4767g;
            if (t1Var2 != null) {
                t1Var2.get();
            }
        }
        return (O) super.get();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.camera.core.impl.utils.futures.a<? super I, ? extends O>, com.google.common.util.concurrent.t1<? extends I>] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.camera.core.impl.utils.futures.a<? super I, ? extends O>, com.google.common.util.concurrent.t1<? extends I>] */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.camera.core.impl.utils.futures.a<? super I, ? extends O>, com.google.common.util.concurrent.t1<? extends I>] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.util.concurrent.CountDownLatch] */
    @Override // java.lang.Runnable
    public void run() {
        ?? r02;
        ?? r03 = (androidx.camera.core.impl.utils.futures.a<? super I, ? extends O>) null;
        try {
            try {
                try {
                    try {
                        try {
                            t1<? extends O> t1VarApply = this.f4763c.apply(n.m(this.f4766f));
                            this.f4767g = t1VarApply;
                            if (isCancelled()) {
                                t1VarApply.cancel(((Boolean) i(this.f4764d)).booleanValue());
                                this.f4767g = null;
                            } else {
                                t1VarApply.addListener(new a(t1VarApply), androidx.camera.core.impl.utils.executor.c.b());
                            }
                        } catch (Exception e10) {
                            d(e10);
                            r02 = r03;
                        }
                    } catch (Error e11) {
                        d(e11);
                        r02 = r03;
                    }
                } finally {
                    this.f4763c = (androidx.camera.core.impl.utils.futures.a<? super I, ? extends O>) r03;
                    this.f4766f = (t1<? extends I>) r03;
                    this.f4765e.countDown();
                }
            } catch (CancellationException unused) {
                cancel(false);
            } catch (ExecutionException e12) {
                d(e12.getCause());
            }
        } catch (UndeclaredThrowableException e13) {
            d(e13.getCause());
            r02 = r03;
        }
    }

    @Override // androidx.camera.core.impl.utils.futures.d, java.util.concurrent.Future
    @q0
    public O get(long j10, @o0 TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (!isDone()) {
            TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
            if (timeUnit != timeUnit2) {
                j10 = timeUnit2.convert(j10, timeUnit);
                timeUnit = timeUnit2;
            }
            t1<? extends I> t1Var = this.f4766f;
            if (t1Var != null) {
                long jNanoTime = System.nanoTime();
                t1Var.get(j10, timeUnit);
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime);
            }
            long jNanoTime2 = System.nanoTime();
            if (this.f4765e.await(j10, timeUnit)) {
                j10 -= Math.max(0L, System.nanoTime() - jNanoTime2);
                t1<? extends O> t1Var2 = this.f4767g;
                if (t1Var2 != null) {
                    t1Var2.get(j10, timeUnit);
                }
            } else {
                throw new TimeoutException();
            }
        }
        return (O) super.get(j10, timeUnit);
    }
}