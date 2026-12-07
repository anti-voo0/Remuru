package io.reactivex.internal.operators.single;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: SingleTakeUntil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r0<T, U> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f102936b;

    /* JADX INFO: compiled from: SingleTakeUntil.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f102937c = -622603812305745221L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b f102939b = new b(this);

        a(io.reactivex.n0<? super T> n0Var) {
            this.f102938a = n0Var;
        }

        void a(Throwable th) {
            io.reactivex.disposables.c andSet;
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar || (andSet = getAndSet(dVar)) == dVar) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            if (andSet != null) {
                andSet.dispose();
            }
            this.f102938a.onError(th);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            b bVar = this.f102939b;
            bVar.getClass();
            io.reactivex.internal.subscriptions.j.a(bVar);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            b bVar = this.f102939b;
            bVar.getClass();
            io.reactivex.internal.subscriptions.j.a(bVar);
            io.reactivex.disposables.c cVar = get();
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (cVar == dVar || getAndSet(dVar) == dVar) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102938a.onError(th);
            }
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            b bVar = this.f102939b;
            bVar.getClass();
            io.reactivex.internal.subscriptions.j.a(bVar);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f102938a.onSuccess(t10);
            }
        }
    }

    /* JADX INFO: compiled from: SingleTakeUntil.java */
    static final class b extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f102940b = 5170026210238877381L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final a<?> f102941a;

        b(a<?> aVar) {
            this.f102941a = aVar;
        }

        public void a() {
            io.reactivex.internal.subscriptions.j.a(this);
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            org.reactivestreams.w wVar = get();
            io.reactivex.internal.subscriptions.j jVar = io.reactivex.internal.subscriptions.j.CANCELLED;
            if (wVar != jVar) {
                lazySet(jVar);
                this.f102941a.a(new CancellationException());
            }
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f102941a.a(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            if (io.reactivex.internal.subscriptions.j.a(this)) {
                this.f102941a.a(new CancellationException());
            }
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    public r0(io.reactivex.q0<T> q0Var, org.reactivestreams.u<U> uVar) {
        this.f102935a = q0Var;
        this.f102936b = uVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        a aVar = new a(n0Var);
        n0Var.onSubscribe(aVar);
        this.f102936b.subscribe(aVar.f102939b);
        this.f102935a.subscribe(aVar);
    }
}