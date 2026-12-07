package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeFlatMapCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b0<T> extends io.reactivex.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.i> f100619b;

    /* JADX INFO: compiled from: MaybeFlatMapCompletable.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100620c = -2177128922851101253L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.f f100621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.i> f100622b;

        a(io.reactivex.f fVar, qb.o<? super T, ? extends io.reactivex.i> oVar) {
            this.f100621a = fVar;
            this.f100622b = oVar;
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
            this.f100621a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100621a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                io.reactivex.i iVarApply = this.f100622b.apply(t10);
                io.reactivex.internal.functions.b.g(iVarApply, "The mapper returned a null CompletableSource");
                io.reactivex.i iVar = iVarApply;
                if (isDisposed()) {
                    return;
                }
                iVar.subscribe(this);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                onError(th);
            }
        }
    }

    public b0(io.reactivex.y<T> yVar, qb.o<? super T, ? extends io.reactivex.i> oVar) {
        this.f100618a = yVar;
        this.f100619b = oVar;
    }

    @Override // io.reactivex.c
    protected void subscribeActual(io.reactivex.f fVar) {
        a aVar = new a(fVar, this.f100619b);
        fVar.onSubscribe(aVar);
        this.f100618a.subscribe(aVar);
    }
}