package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeTakeUntilMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h1<T, U> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<U> f100755b;

    /* JADX INFO: compiled from: MaybeTakeUntilMaybe.java */
    static final class a<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100756c = -2187421758664251153L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100757a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C1094a<U> f100758b = new C1094a<>(this);

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.h1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeTakeUntilMaybe.java */
        static final class C1094a<U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<U> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f100759b = -1266041316834525931L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final a<?, U> f100760a;

            C1094a(a<?, U> aVar) {
                this.f100760a = aVar;
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f100760a.a();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f100760a.b(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(Object obj) {
                this.f100760a.a();
            }
        }

        a(io.reactivex.v<? super T> vVar) {
            this.f100757a = vVar;
        }

        void a() {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f100757a.onComplete();
            }
        }

        void b(Throwable th) {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f100757a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.disposables.d.a(this.f100758b);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this.f100758b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100757a.onComplete();
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f100758b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100757a.onError(th);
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
            io.reactivex.internal.disposables.d.a(this.f100758b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100757a.onSuccess(t10);
            }
        }
    }

    public h1(io.reactivex.y<T> yVar, io.reactivex.y<U> yVar2) {
        super(yVar);
        this.f100755b = yVar2;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        this.f100755b.subscribe(aVar.f100758b);
        this.f100599a.subscribe(aVar);
    }
}