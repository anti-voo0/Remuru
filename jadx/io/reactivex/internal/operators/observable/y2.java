package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableSampleWithObservable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y2<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<?> f102511b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f102512c;

    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    static final class a<T> extends c<T> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final long f102513h = -3029755663834015785L;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final AtomicInteger f102514f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        volatile boolean f102515g;

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.g0<?> g0Var) {
            super(i0Var, g0Var);
            this.f102514f = new AtomicInteger();
        }

        @Override // io.reactivex.internal.operators.observable.y2.c
        void b() {
            this.f102515g = true;
            if (this.f102514f.getAndIncrement() == 0) {
                c();
                this.f102518a.onComplete();
            }
        }

        @Override // io.reactivex.internal.operators.observable.y2.c
        void e() {
            if (this.f102514f.getAndIncrement() == 0) {
                do {
                    boolean z10 = this.f102515g;
                    c();
                    if (z10) {
                        this.f102518a.onComplete();
                        return;
                    }
                } while (this.f102514f.decrementAndGet() != 0);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    static final class b<T> extends c<T> {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final long f102516f = -3029755663834015785L;

        b(io.reactivex.i0<? super T> i0Var, io.reactivex.g0<?> g0Var) {
            super(i0Var, g0Var);
        }

        @Override // io.reactivex.internal.operators.observable.y2.c
        void b() {
            this.f102518a.onComplete();
        }

        @Override // io.reactivex.internal.operators.observable.y2.c
        void e() {
            c();
        }
    }

    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    static abstract class c<T> extends AtomicReference<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102517e = -3517602651313910099L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.g0<?> f102519b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102520c = new AtomicReference<>();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f102521d;

        c(io.reactivex.i0<? super T> i0Var, io.reactivex.g0<?> g0Var) {
            this.f102518a = i0Var;
            this.f102519b = g0Var;
        }

        public void a() {
            this.f102521d.dispose();
            b();
        }

        abstract void b();

        void c() {
            T andSet = getAndSet(null);
            if (andSet != null) {
                this.f102518a.onNext(andSet);
            }
        }

        public void d(Throwable th) {
            this.f102521d.dispose();
            this.f102518a.onError(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102520c);
            this.f102521d.dispose();
        }

        abstract void e();

        boolean f(io.reactivex.disposables.c cVar) {
            return io.reactivex.internal.disposables.d.f(this.f102520c, cVar);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102520c.get() == io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this.f102520c);
            b();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102520c);
            this.f102518a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            lazySet(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102521d, cVar)) {
                this.f102521d = cVar;
                this.f102518a.onSubscribe(this);
                if (this.f102520c.get() == null) {
                    this.f102519b.b(new d(this));
                }
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSampleWithObservable.java */
    static final class d<T> implements io.reactivex.i0<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final c<T> f102522a;

        d(c<T> cVar) {
            this.f102522a = cVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102522a.a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102522a.d(th);
        }

        @Override // io.reactivex.i0
        public void onNext(Object obj) {
            this.f102522a.e();
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102522a.f(cVar);
        }
    }

    public y2(io.reactivex.g0<T> g0Var, io.reactivex.g0<?> g0Var2, boolean z10) {
        super(g0Var);
        this.f102511b = g0Var2;
        this.f102512c = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.observers.m mVar = new io.reactivex.observers.m(i0Var, false);
        if (this.f102512c) {
            this.f101221a.b(new a(mVar, this.f102511b));
        } else {
            this.f101221a.b(new b(mVar, this.f102511b));
        }
    }
}