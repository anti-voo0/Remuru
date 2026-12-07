package io.reactivex.internal.operators.maybe;

import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeTimeoutMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j1<T, U> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<U> f100775b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final io.reactivex.y<? extends T> f100776c;

    /* JADX INFO: compiled from: MaybeTimeoutMaybe.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100777b = 8663801314800248617L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100778a;

        a(io.reactivex.v<? super T> vVar) {
            this.f100778a = vVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100778a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100778a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100778a.onSuccess(t10);
        }
    }

    /* JADX INFO: compiled from: MaybeTimeoutMaybe.java */
    static final class b<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100779e = -5955289211445418871L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100780a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final c<T, U> f100781b = new c<>(this);

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.y<? extends T> f100782c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final a<T> f100783d;

        b(io.reactivex.v<? super T> vVar, io.reactivex.y<? extends T> yVar) {
            this.f100780a = vVar;
            this.f100782c = yVar;
            this.f100783d = yVar != null ? new a<>(vVar) : null;
        }

        public void a() {
            if (io.reactivex.internal.disposables.d.a(this)) {
                io.reactivex.y<? extends T> yVar = this.f100782c;
                if (yVar == null) {
                    this.f100780a.onError(new TimeoutException());
                } else {
                    yVar.subscribe(this.f100783d);
                }
            }
        }

        public void b(Throwable th) {
            if (io.reactivex.internal.disposables.d.a(this)) {
                this.f100780a.onError(th);
            } else {
                io.reactivex.plugins.a.Y(th);
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.disposables.d.a(this.f100781b);
            a<T> aVar = this.f100783d;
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
            io.reactivex.internal.disposables.d.a(this.f100781b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100780a.onComplete();
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f100781b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100780a.onError(th);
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
            io.reactivex.internal.disposables.d.a(this.f100781b);
            io.reactivex.internal.disposables.d dVar = io.reactivex.internal.disposables.d.DISPOSED;
            if (getAndSet(dVar) != dVar) {
                this.f100780a.onSuccess(t10);
            }
        }
    }

    /* JADX INFO: compiled from: MaybeTimeoutMaybe.java */
    static final class c<T, U> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final long f100784b = 8663801314800248617L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final b<T, U> f100785a;

        c(b<T, U> bVar) {
            this.f100785a = bVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100785a.a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100785a.b(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(Object obj) {
            this.f100785a.a();
        }
    }

    public j1(io.reactivex.y<T> yVar, io.reactivex.y<U> yVar2, io.reactivex.y<? extends T> yVar3) {
        super(yVar);
        this.f100775b = yVar2;
        this.f100776c = yVar3;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        b bVar = new b(vVar, this.f100776c);
        vVar.onSubscribe(bVar);
        this.f100775b.subscribe(bVar.f100781b);
        this.f100599a.subscribe(bVar);
    }
}