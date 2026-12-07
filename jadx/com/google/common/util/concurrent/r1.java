package com.google.common.util.concurrent;

import com.google.common.util.concurrent.r1;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: JdkFutureAdapters.java */
/* JADX INFO: loaded from: classes4.dex */
@com.google.common.annotations.c
@com.google.common.annotations.d
@o0
public final class r1 {
    private r1() {
    }

    public static <V> t1<V> a(Future<V> future) {
        return future instanceof t1 ? (t1) future : new a(future);
    }

    public static <V> t1<V> b(Future<V> future, Executor executor) {
        executor.getClass();
        return future instanceof t1 ? (t1) future : new a(future, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: JdkFutureAdapters.java */
    static class a<V> extends a1<V> implements t1<V> {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final ThreadFactory f85108e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final Executor f85109f;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Executor f85110a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final q0 f85111b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final AtomicBoolean f85112c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final Future<V> f85113d;

        static {
            y2 y2Var = new y2();
            y2Var.e(true);
            y2Var.f("ListenableFutureAdapter-thread-%d");
            ThreadFactory threadFactoryB = y2Var.b();
            f85108e = threadFactoryB;
            f85109f = Executors.newCachedThreadPool(threadFactoryB);
        }

        a(Future<V> delegate, Executor adapterExecutor) {
            this.f85111b = new q0();
            this.f85112c = new AtomicBoolean(false);
            delegate.getClass();
            this.f85113d = delegate;
            adapterExecutor.getClass();
            this.f85110a = adapterExecutor;
        }

        public static /* synthetic */ void Q4(a aVar) {
            aVar.getClass();
            try {
                d3.f(aVar.f85113d);
            } catch (Throwable unused) {
            }
            aVar.f85111b.b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.google.common.util.concurrent.a1, com.google.common.collect.l5
        public Future<V> P4() {
            return this.f85113d;
        }

        @Override // com.google.common.util.concurrent.t1
        public void addListener(Runnable listener, Executor exec) {
            this.f85111b.a(listener, exec);
            if (this.f85112c.compareAndSet(false, true)) {
                if (this.f85113d.isDone()) {
                    this.f85111b.b();
                } else {
                    this.f85110a.execute(new Runnable() { // from class: com.google.common.util.concurrent.q1
                        @Override // java.lang.Runnable
                        public final void run() {
                            r1.a.Q4(this.f85100a);
                        }
                    });
                }
            }
        }

        a(Future<V> delegate) {
            this(delegate, f85109f);
        }
    }
}