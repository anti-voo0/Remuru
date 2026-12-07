package io.reactivex.internal.operators.observable;

import a0.d;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableMergeWithMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<? extends T> f101239b;

    /* JADX INFO: compiled from: ObservableMergeWithMaybe.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private static final long f101240j = -4592979584110982903L;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        static final int f101241k = 1;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        static final int f101242l = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101243a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f101244b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final C1110a<T> f101245c = new C1110a<>(this);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f101246d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        volatile rb.n<T> f101247e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        T f101248f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f101249g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        volatile boolean f101250h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        volatile int f101251i;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.a2$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableMergeWithMaybe.java */
        static final class C1110a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f101252b = -2935427570954647017L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<T> f101253a;

            C1110a(a<T> aVar) {
                this.f101253a = aVar;
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f101253a.d();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f101253a.e(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(T t10) {
                this.f101253a.f(t10);
            }
        }

        a(io.reactivex.i0<? super T> i0Var) {
            this.f101243a = i0Var;
        }

        void a() {
            if (getAndIncrement() == 0) {
                b();
            }
        }

        void b() {
            io.reactivex.i0<? super T> i0Var = this.f101243a;
            int iAddAndGet = 1;
            while (!this.f101249g) {
                if (this.f101246d.get() != null) {
                    this.f101248f = null;
                    this.f101247e = null;
                    io.reactivex.internal.util.c cVar = this.f101246d;
                    cVar.getClass();
                    i0Var.onError(io.reactivex.internal.util.k.c(cVar));
                    return;
                }
                int i10 = this.f101251i;
                if (i10 == 1) {
                    T t10 = this.f101248f;
                    this.f101248f = null;
                    this.f101251i = 2;
                    i0Var.onNext(t10);
                    i10 = 2;
                }
                boolean z10 = this.f101250h;
                rb.n<T> nVar = this.f101247e;
                d.a aVarPoll = nVar != null ? nVar.poll() : null;
                boolean z11 = aVarPoll == null;
                if (z10 && z11 && i10 == 2) {
                    this.f101247e = null;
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
            this.f101248f = null;
            this.f101247e = null;
        }

        rb.n<T> c() {
            rb.n<T> nVar = this.f101247e;
            if (nVar != null) {
                return nVar;
            }
            io.reactivex.internal.queue.c cVar = new io.reactivex.internal.queue.c(io.reactivex.l.bufferSize());
            this.f101247e = cVar;
            return cVar;
        }

        void d() {
            this.f101251i = 2;
            a();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101249g = true;
            io.reactivex.internal.disposables.d.a(this.f101244b);
            io.reactivex.internal.disposables.d.a(this.f101245c);
            if (getAndIncrement() == 0) {
                this.f101247e = null;
                this.f101248f = null;
            }
        }

        void e(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101246d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f101244b);
                a();
            }
        }

        void f(T t10) {
            if (compareAndSet(0, 1)) {
                this.f101243a.onNext(t10);
                this.f101251i = 2;
            } else {
                this.f101248f = t10;
                this.f101251i = 1;
                if (getAndIncrement() != 0) {
                    return;
                }
            }
            b();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f101244b.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101250h = true;
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.util.c cVar = this.f101246d;
            cVar.getClass();
            if (!io.reactivex.internal.util.k.a(cVar, th)) {
                io.reactivex.plugins.a.Y(th);
            } else {
                io.reactivex.internal.disposables.d.a(this.f101245c);
                a();
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (compareAndSet(0, 1)) {
                this.f101243a.onNext(t10);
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
            io.reactivex.internal.disposables.d.f(this.f101244b, cVar);
        }
    }

    public a2(io.reactivex.b0<T> b0Var, io.reactivex.y<? extends T> yVar) {
        super(b0Var);
        this.f101239b = yVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        this.f101221a.b(aVar);
        this.f101239b.subscribe(aVar.f101245c);
    }
}