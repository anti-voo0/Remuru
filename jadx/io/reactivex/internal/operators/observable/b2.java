package io.reactivex.internal.operators.observable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableMergeWithSingle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.q0<? extends T> f101300b;

    /* JADX INFO: compiled from: ObservableMergeWithSingle.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f101301j = -4592979584110982903L;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f101302k = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f101303l = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101305b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1111a<T> f101306c = new C1111a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101307d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile rb.n<T> f101308e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        T f101309f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101310g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101311h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile int f101312i;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.b2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableMergeWithSingle.java */
        static final class C1111a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101313b = -2935427570954647017L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<T> f101314a;

            C1111a(a<T> aVar) {
                this.f101314a = aVar;
            }

            @Override // io.reactivex.n0
            public void onError(Throwable th) {
                this.f101314a.d(th);
            }

            @Override // io.reactivex.n0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.n0
            public void onSuccess(T t10) {
                this.f101314a.e(t10);
            }
        }

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101304a = i0Var;
        }

        void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        void b() {
            io.reactivex.i0<? super T> i0Var = this.f101304a;
            int iAddAndGet = 1;
            while (!this.f101310g) {
                if (this.f101307d.get() != null) {
                    this.f101309f = null;
                    this.f101308e = null;
                    io.reactivex.internal.util.c cVar = this.f101307d;
                    cVar.getClass();
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                int i10 = this.f101312i;
                if (i10 == 1) {
                    T t10 = this.f101309f;
                    this.f101309f = null;
                    this.f101312i = 2;
                    i0Var.onNext(t10);
                    i10 = 2;
                }
                boolean z10 = this.f101311h;
                rb.n<T> nVar = this.f101308e;
                d.a aVarPoll = nVar != null ? nVar.poll() : null;
                boolean z11 = aVarPoll == null;
                if (z10 && z11 && i10 == 2) {
                    this.f101308e = null;
                    i0Var.onComplete();
                    return;
                } else if (z11) {
                    iAddAndGet = addAndGet(-iAddAndGet);
                    if (iAddAndGet == 0) {
                        return;
                    }
                } else {
                    i0Var.onNext(aVarPoll);
                }
            }
            this.f101309f = null;
            this.f101308e = null;
        }

        rb.n<T> c() {
            rb.n<T> nVar = this.f101308e;
            if (nVar != null) {
                return nVar;
            }
            io.reactivex.internal.queue.c cVar = new io.reactivex.internal.queue.c(io.reactivex.l.bufferSize());
            this.f101308e = cVar;
            return cVar;
        }

        void d(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101307d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f101305b);
                a();
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101310g = true;
            io.reactivex.internal.disposables.d.a(this.f101305b);
            io.reactivex.internal.disposables.d.a(this.f101306c);
            if (getAndIncrement() == 0) {
                this.f101308e = null;
                this.f101309f = null;
            }
        }

        void e(T t10) {
            if (compareAndSet(0, 1)) {
                this.f101304a.onNext(t10);
                this.f101312i = 2;
            } else {
                this.f101309f = t10;
                this.f101312i = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f101305b.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101311h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101307d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f101306c);
                a();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                this.f101304a.onNext(t10);
                if (decrementAndGet() == 0) {
                    return;
                }
            } else {
                c().offer(t10);
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f101305b, cVar);
        }
    }

    public b2(io.reactivex.b0<T> b0Var, io.reactivex.q0<? extends T> q0Var) {
        super(b0Var);
        this.f101300b = q0Var;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        this.f101221a.b(aVar);
        this.f101300b.subscribe(aVar.f101306c);
    }
}