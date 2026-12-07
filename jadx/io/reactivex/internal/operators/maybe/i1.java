package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeTakeUntilPublisher.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i1<T, U> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.reactivestreams.u<U> f100765b;

    /* JADX INFO: compiled from: MaybeTakeUntilPublisher.java */
    static final class a<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100766c = -2187421758664251153L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100767a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C1095a<U> f100768b = new C1095a<>(this);

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.i1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeTakeUntilPublisher.java */
        static final class C1095a<U> extends AtomicReference<org.reactivestreams.w> implements io.reactivex.q<U> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f100769b = -1266041316834525931L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, U> f100770a;

            C1095a(a<?, U> aVar) {
                this.f100770a = aVar;
            }

            @Override // org.reactivestreams.v
            public void onComplete() {
                this.f100770a.a();
            }

            @Override // org.reactivestreams.v
            public void onError(Throwable th) {
                this.f100770a.b(th);
            }

            @Override // org.reactivestreams.v
            public void onNext(Object obj) {
                io.reactivex.internal.subscriptions.j.a(this);
                this.f100770a.a();
            }

            @Override // io.reactivex.q, org.reactivestreams.v
            public void onSubscribe(org.reactivestreams.w wVar) {
                io.reactivex.internal.subscriptions.j.i(this, wVar, Long.MAX_VALUE);
            }
        }

        a(io.reactivex.v<? super T> vVar) {
            this.f100767a = vVar;
        }

        void a() {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f100767a.onComplete();
            }
        }

        void b(Throwable th) {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f100767a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.subscriptions.j.a(this.f100768b);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            io.reactivex.internal.subscriptions.j.a(this.f100768b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100767a.onComplete();
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            io.reactivex.internal.subscriptions.j.a(this.f100768b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100767a.onError(th);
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
            io.reactivex.internal.subscriptions.j.a(this.f100768b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100767a.onSuccess(t10);
            }
        }
    }

    public i1(io.reactivex.y<T> yVar, org.reactivestreams.u<U> uVar) {
        super(yVar);
        this.f100765b = uVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f100765b.subscribe(aVar.f100768b);
        this.f100599a.subscribe(aVar);
    }
}