package io.reactivex.internal.operators.maybe;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeTimeoutPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k1<T, U> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f100790b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.y<? extends T> f100791c;

    /* JADX INFO: compiled from: MaybeTimeoutPublisher.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100792b = 8663801314800248617L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100793a;

        a(io.reactivex.v<? super T> vVar) {
            this.f100793a = vVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100793a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100793a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100793a.onSuccess(t10);
        }
    }

    /* JADX INFO: compiled from: MaybeTimeoutPublisher.java */
    static final class b<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100794e = -5955289211445418871L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100795a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, U> f100796b = new c<>(this);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.y<? extends T> f100797c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a<T> f100798d;

        b(io.reactivex.v<? super T> vVar, io.reactivex.y<? extends T> yVar) {
            this.f100795a = vVar;
            this.f100797c = yVar;
            this.f100798d = yVar != null ? new a<>(vVar) : null;
        }

        public void a() {
            if (io.reactivex.internal.disposables.d.a(this)) {
                io.reactivex.y<? extends T> yVar = this.f100797c;
                if (yVar == null) {
                    this.f100795a.onError(new TimeoutException());
                } else {
                    yVar.subscribe(this.f100798d);
                }
            }
        }

        public void b(Throwable th) {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f100795a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.subscriptions.j.a(this.f100796b);
            a<T> aVar = this.f100798d;
            if (aVar != null) {
                io.reactivex.internal.disposables.d.a(aVar);
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            io.reactivex.internal.subscriptions.j.a(this.f100796b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100795a.onComplete();
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f100796b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100795a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            io.reactivex.internal.subscriptions.j.a(this.f100796b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100795a.onSuccess(t10);
            }
        }
    }

    /* JADX INFO: compiled from: MaybeTimeoutPublisher.java */
    static final class c<T, U> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100799b = 8663801314800248617L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, U> f100800a;

        c(b<T, U> bVar) {
            this.f100800a = bVar;
        }

        @Override // org.reactivestreams.v
        public void onComplete() {
            this.f100800a.a();
        }

        @Override // org.reactivestreams.v
        public void onError(Throwable th) {
            this.f100800a.b(th);
        }

        @Override // org.reactivestreams.v
        public void onNext(Object obj) {
            get().cancel();
            this.f100800a.a();
        }

        @Override // io.reactivex.q, org.reactivestreams.v
        public void onSubscribe(org.reactivestreams.w wVar) {
            io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
        }
    }

    public k1(io.reactivex.y<T> yVar, org.reactivestreams.u<U> uVar, io.reactivex.y<? extends T> yVar2) {
        super(yVar);
        this.f100790b = uVar;
        this.f100791c = yVar2;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        b bVar = new b(vVar, this.f100791c);
        vVar.onSubscribe(bVar);
        this.f100790b.subscribe(bVar.f100796b);
        this.f100599a.subscribe(bVar);
    }
}