package androidx.camera.core.impl.utils.futures;

import androidx.annotation.o0;
import androidx.annotation.q0;
import androidx.camera.core.impl.utils.futures.o;
import androidx.concurrent.futures.d;
import androidx.core.util.t;
import com.google.common.util.concurrent.t1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: Futures.java */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final i.a<?, ?> f4793a = new b();

    /* JADX INFO: Add missing generic type declarations: [I, O] */
    /* JADX INFO: compiled from: Futures.java */
    class a<I, O> implements androidx.camera.core.impl.utils.futures.a<I, O> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ i.a f4794a;

        a(i.a aVar) {
            this.f4794a = aVar;
        }

        @Override // androidx.camera.core.impl.utils.futures.a
        @o0
        public t1<O> apply(I i10) {
            return n.p(this.f4794a.apply(i10));
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    class b implements i.a<Object, Object> {
        b() {
        }

        @Override // i.a
        public Object apply(Object obj) {
            return obj;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* JADX INFO: compiled from: Futures.java */
    class c<I> implements androidx.camera.core.impl.utils.futures.c<I> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d.a f4795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i.a f4796b;

        c(d.a aVar, i.a aVar2) {
            this.f4795a = aVar;
            this.f4796b = aVar2;
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onFailure(@o0 Throwable th) {
            this.f4795a.f(th);
        }

        @Override // androidx.camera.core.impl.utils.futures.c
        public void onSuccess(@q0 I i10) {
            try {
                this.f4795a.c(this.f4796b.apply(i10));
            } catch (Throwable th) {
                this.f4795a.f(th);
            }
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    class d implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ t1 f4797a;

        d(t1 t1Var) {
            this.f4797a = t1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4797a.cancel(true);
        }
    }

    /* JADX INFO: compiled from: Futures.java */
    private static final class e<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Future<V> f4798a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final androidx.camera.core.impl.utils.futures.c<? super V> f4799b;

        e(Future<V> future, androidx.camera.core.impl.utils.futures.c<? super V> cVar) {
            this.f4798a = future;
            this.f4799b = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f4799b.onSuccess(n.l(this.f4798a));
            } catch (Error e10) {
                e = e10;
                this.f4799b.onFailure(e);
            } catch (RuntimeException e11) {
                e = e11;
                this.f4799b.onFailure(e);
            } catch (ExecutionException e12) {
                Throwable cause = e12.getCause();
                if (cause == null) {
                    this.f4799b.onFailure(e12);
                } else {
                    this.f4799b.onFailure(cause);
                }
            }
        }

        @o0
        public String toString() {
            return e.class.getSimpleName() + "," + this.f4799b;
        }
    }

    private n() {
    }

    public static /* synthetic */ Object a(final t1 t1Var, ScheduledExecutorService scheduledExecutorService, final Object obj, final boolean z10, long j10, final d.a aVar) {
        t(t1Var, aVar);
        if (!t1Var.isDone()) {
            final ScheduledFuture<?> scheduledFutureSchedule = scheduledExecutorService.schedule(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.j
                @Override // java.lang.Runnable
                public final void run() {
                    n.h(aVar, obj, z10, t1Var);
                }
            }, j10, TimeUnit.MILLISECONDS);
            t1Var.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.k
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }
        return "TimeoutFuture[" + t1Var + "]";
    }

    public static /* synthetic */ Object c(t1 t1Var, d.a aVar) {
        v(false, t1Var, f4793a, aVar, androidx.camera.core.impl.utils.executor.c.b());
        return "nonCancellationPropagating[" + t1Var + "]";
    }

    public static /* synthetic */ Object d(final t1 t1Var, ScheduledExecutorService scheduledExecutorService, final long j10, final d.a aVar) {
        t(t1Var, aVar);
        if (!t1Var.isDone()) {
            final ScheduledFuture scheduledFutureSchedule = scheduledExecutorService.schedule(new Callable() { // from class: androidx.camera.core.impl.utils.futures.l
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return Boolean.valueOf(aVar.f(new TimeoutException("Future[" + t1Var + "] is not done within " + j10 + " ms.")));
                }
            }, j10, TimeUnit.MILLISECONDS);
            t1Var.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.m
                @Override // java.lang.Runnable
                public final void run() {
                    scheduledFutureSchedule.cancel(true);
                }
            }, androidx.camera.core.impl.utils.executor.c.b());
        }
        return "TimeoutFuture[" + t1Var + "]";
    }

    public static /* synthetic */ Object f(t1 t1Var, final d.a aVar) {
        t1Var.addListener(new Runnable() { // from class: androidx.camera.core.impl.utils.futures.g
            @Override // java.lang.Runnable
            public final void run() {
                aVar.c(null);
            }
        }, androidx.camera.core.impl.utils.executor.c.b());
        return "transformVoidFuture [" + t1Var + "]";
    }

    public static /* synthetic */ void h(d.a aVar, Object obj, boolean z10, t1 t1Var) {
        aVar.c(obj);
        if (z10) {
            t1Var.cancel(true);
        }
    }

    public static <V> void j(@o0 t1<V> t1Var, @o0 androidx.camera.core.impl.utils.futures.c<? super V> cVar, @o0 Executor executor) {
        cVar.getClass();
        t1Var.addListener(new e(t1Var, cVar), executor);
    }

    @o0
    public static <V> t1<List<V>> k(@o0 Collection<? extends t1<? extends V>> collection) {
        return new p(new ArrayList(collection), true, androidx.camera.core.impl.utils.executor.c.b());
    }

    @q0
    public static <V> V l(@o0 Future<V> future) throws ExecutionException {
        t.o(future.isDone(), "Future was expected to be done, " + future);
        return (V) m(future);
    }

    @q0
    public static <V> V m(@o0 Future<V> future) throws ExecutionException {
        V v10;
        boolean z10 = false;
        while (true) {
            try {
                v10 = future.get();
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
        return v10;
    }

    @o0
    public static <V> t1<V> n(@o0 Throwable th) {
        return new o.a(th);
    }

    @o0
    public static <V> ScheduledFuture<V> o(@o0 Throwable th) {
        return new o.b(th);
    }

    @o0
    public static <V> t1<V> p(@q0 V v10) {
        return v10 == null ? o.c.f4802c : new o.c(v10);
    }

    @o0
    public static <V> t1<V> q(final long j10, @o0 final ScheduledExecutorService scheduledExecutorService, @o0 final t1<V> t1Var) {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.utils.futures.e
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return n.d(t1Var, scheduledExecutorService, j10, aVar);
            }
        });
    }

    @o0
    public static <V> t1<V> r(final long j10, @o0 final ScheduledExecutorService scheduledExecutorService, @q0 final V v10, final boolean z10, @o0 final t1<V> t1Var) {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.utils.futures.i
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return n.a(t1Var, scheduledExecutorService, v10, z10, j10, aVar);
            }
        });
    }

    @o0
    public static <V> t1<V> s(@o0 final t1<V> t1Var) {
        t1Var.getClass();
        return t1Var.isDone() ? t1Var : androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.utils.futures.h
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return n.c(t1Var, aVar);
            }
        });
    }

    public static <V> void t(@o0 t1<V> t1Var, @o0 d.a<V> aVar) {
        v(true, t1Var, f4793a, aVar, androidx.camera.core.impl.utils.executor.c.b());
    }

    public static <I, O> void u(@o0 t1<I> t1Var, @o0 i.a<? super I, ? extends O> aVar, @o0 d.a<O> aVar2, @o0 Executor executor) {
        v(true, t1Var, aVar, aVar2, executor);
    }

    private static <I, O> void v(boolean z10, @o0 t1<I> t1Var, @o0 i.a<? super I, ? extends O> aVar, @o0 d.a<O> aVar2, @o0 Executor executor) {
        t1Var.getClass();
        aVar.getClass();
        aVar2.getClass();
        executor.getClass();
        j(t1Var, new c(aVar2, aVar), executor);
        if (z10) {
            aVar2.a(new d(t1Var), androidx.camera.core.impl.utils.executor.c.b());
        }
    }

    @o0
    public static <V> t1<List<V>> w(@o0 Collection<? extends t1<? extends V>> collection) {
        return new p(new ArrayList(collection), false, androidx.camera.core.impl.utils.executor.c.b());
    }

    @o0
    public static <I, O> t1<O> x(@o0 t1<I> t1Var, @o0 i.a<? super I, ? extends O> aVar, @o0 Executor executor) {
        aVar.getClass();
        return y(t1Var, new a(aVar), executor);
    }

    @o0
    public static <I, O> t1<O> y(@o0 t1<I> t1Var, @o0 androidx.camera.core.impl.utils.futures.a<? super I, ? extends O> aVar, @o0 Executor executor) {
        androidx.camera.core.impl.utils.futures.b bVar = new androidx.camera.core.impl.utils.futures.b(aVar, t1Var);
        t1Var.addListener(bVar, executor);
        return bVar;
    }

    @o0
    public static <V> t1<Void> z(@o0 final t1<V> t1Var) {
        return androidx.concurrent.futures.d.a(new d.c() { // from class: androidx.camera.core.impl.utils.futures.f
            @Override // androidx.concurrent.futures.d.c
            public final Object a(d.a aVar) {
                return n.f(t1Var, aVar);
            }
        });
    }
}