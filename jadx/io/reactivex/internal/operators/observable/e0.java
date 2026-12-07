package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableDebounceTimed.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101436b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f101437c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f101438d;

    /* JADX INFO: compiled from: ObservableDebounceTimed.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements Runnable, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f101439e = 6812032969491025141L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final T f101440a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101441b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final b<T> f101442c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final AtomicBoolean f101443d = new AtomicBoolean();

        a(T t10, long j10, b<T> bVar) {
            this.f101440a = t10;
            this.f101441b = j10;
            this.f101442c = bVar;
        }

        public void a(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f101443d.compareAndSet(false, true)) {
                this.f101442c.a(this.f101441b, this.f101440a, this);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableDebounceTimed.java */
    static final class b<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101445b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f101446c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f101447d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f101448e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f101449f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile long f101450g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        boolean f101451h;

        b(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, j0.c cVar) {
            this.f101444a = i0Var;
            this.f101445b = j10;
            this.f101446c = timeUnit;
            this.f101447d = cVar;
        }

        void a(long j10, T t10, a<T> aVar) {
            if (j10 == this.f101450g) {
                this.f101444a.onNext(t10);
                aVar.getClass();
                io.reactivex.internal.disposables.d.a(aVar);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101448e.dispose();
            this.f101447d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101447d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101451h) {
                return;
            }
            this.f101451h = true;
            io.reactivex.disposables.c cVar = this.f101449f;
            if (cVar != null) {
                cVar.dispose();
            }
            a aVar = (a) cVar;
            if (aVar != null) {
                aVar.run();
            }
            this.f101444a.onComplete();
            this.f101447d.dispose();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101451h) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            io.reactivex.disposables.c cVar = this.f101449f;
            if (cVar != null) {
                cVar.dispose();
            }
            this.f101451h = true;
            this.f101444a.onError(th);
            this.f101447d.dispose();
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101451h) {
                return;
            }
            long j10 = this.f101450g + 1;
            this.f101450g = j10;
            io.reactivex.disposables.c cVar = this.f101449f;
            if (cVar != null) {
                cVar.dispose();
            }
            a aVar = new a(t10, j10, this);
            this.f101449f = aVar;
            io.reactivex.internal.disposables.d.c(aVar, this.f101447d.c(aVar, this.f101445b, this.f101446c));
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101448e, cVar)) {
                this.f101448e = cVar;
                this.f101444a.onSubscribe(this);
            }
        }
    }

    public e0(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(g0Var);
        this.f101436b = j10;
        this.f101437c = timeUnit;
        this.f101438d = j0Var;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new b(new io.reactivex.observers.m(i0Var, false), this.f101436b, this.f101437c, this.f101438d.d()));
    }
}