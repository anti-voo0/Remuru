package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeSwitchIfEmpty.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f1<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.y<? extends T> f100716b;

    /* JADX INFO: compiled from: MaybeSwitchIfEmpty.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100717c = -2223459372976438024L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.y<? extends T> f100719b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.f1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeSwitchIfEmpty.java */
        static final class C1091a<T> implements io.reactivex.v<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.v<? super T> f100720a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final AtomicReference<io.reactivex.disposables.c> f100721b;

            C1091a(io.reactivex.v<? super T> vVar, AtomicReference<io.reactivex.disposables.c> atomicReference) {
                this.f100720a = vVar;
                this.f100721b = atomicReference;
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f100720a.onComplete();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f100720a.onError(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this.f100721b, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(T t10) {
                this.f100720a.onSuccess(t10);
            }
        }

        a(io.reactivex.v<? super T> vVar, io.reactivex.y<? extends T> yVar) {
            this.f100718a = vVar;
            this.f100719b = yVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            io.reactivex.disposables.c cVar = get();
            if (cVar == io.reactivex.internal.disposables.d.DISPOSED || !compareAndSet(cVar, null)) {
                return;
            }
            this.f100719b.subscribe(new C1091a(this.f100718a, this));
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100718a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100718a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100718a.onSuccess(t10);
        }
    }

    public f1(io.reactivex.y<T> yVar, io.reactivex.y<? extends T> yVar2) {
        super(yVar);
        this.f100716b = yVar2;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100716b));
    }
}