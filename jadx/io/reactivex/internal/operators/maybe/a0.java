package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatMapBiSelector.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a0<T, U, R> extends io.reactivex.internal.operators.maybe.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.y<? extends U>> f100600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.c<? super T, ? super U, ? extends R> f100601c;

    /* JADX INFO: compiled from: MaybeFlatMapBiSelector.java */
    static final class a<T, U, R> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.y<? extends U>> f100602a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final C1088a<T, U, R> f100603b;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.a0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeFlatMapBiSelector.java */
        static final class C1088a<T, U, R> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<U> {

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private static final long f100604d = -2897979525538174559L;

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.v<? super R> f100605a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final qb.c<? super T, ? super U, ? extends R> f100606b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            T f100607c;

            C1088a(io.reactivex.v<? super R> vVar, qb.c<? super T, ? super U, ? extends R> cVar) {
                this.f100605a = vVar;
                this.f100606b = cVar;
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f100605a.onComplete();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f100605a.onError(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(U u10) {
                T t10 = this.f100607c;
                this.f100607c = null;
                try {
                    R rApply = this.f100606b.apply(t10, u10);
                    io.reactivex.internal.functions.b.g(rApply, "The resultSelector returned a null value");
                    this.f100605a.onSuccess(rApply);
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    this.f100605a.onError(th);
                }
            }
        }

        a(io.reactivex.v<? super R> vVar, qb.o<? super T, ? extends io.reactivex.y<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar) {
            this.f100603b = new C1088a<>(vVar, cVar);
            this.f100602a = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f100603b);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f100603b.get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100603b.f100605a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100603b.f100605a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this.f100603b, cVar)) {
                this.f100603b.f100605a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                io.reactivex.y<? extends U> yVarApply = this.f100602a.apply(t10);
                io.reactivex.internal.functions.b.g(yVarApply, "The mapper returned a null MaybeSource");
                io.reactivex.y<? extends U> yVar = yVarApply;
                if (io.reactivex.internal.disposables.d.c(this.f100603b, null)) {
                    C1088a<T, U, R> c1088a = this.f100603b;
                    c1088a.f100607c = t10;
                    yVar.subscribe(c1088a);
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100603b.f100605a.onError(th);
            }
        }
    }

    public a0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends io.reactivex.y<? extends U>> oVar, qb.c<? super T, ? super U, ? extends R> cVar) {
        super(yVar);
        this.f100600b = oVar;
        this.f100601c = cVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100600b, this.f100601c));
    }
}