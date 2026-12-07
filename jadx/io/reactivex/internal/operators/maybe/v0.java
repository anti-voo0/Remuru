package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeMap.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v0<T, R> extends io.reactivex.internal.operators.maybe.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends R> f100927b;

    /* JADX INFO: compiled from: MaybeMap.java */
    static final class a<T, R> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f100928a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends R> f100929b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100930c;

        a(io.reactivex.v<? super R> vVar, qb.o<? super T, ? extends R> oVar) {
            this.f100928a = vVar;
            this.f100929b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.disposables.c cVar = this.f100930c;
            this.f100930c = io.reactivex.internal.disposables.d.DISPOSED;
            cVar.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100930c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100928a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100928a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100930c, cVar)) {
                this.f100930c = cVar;
                this.f100928a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                R rApply = this.f100929b.apply(t10);
                io.reactivex.internal.functions.b.g(rApply, "The mapper returned a null item");
                this.f100928a.onSuccess(rApply);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100928a.onError(th);
            }
        }
    }

    public v0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends R> oVar) {
        super(yVar);
        this.f100927b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100927b));
    }
}