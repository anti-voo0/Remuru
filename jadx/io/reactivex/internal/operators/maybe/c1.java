package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: MaybeOnErrorReturn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c1<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends T> f100649b;

    /* JADX INFO: compiled from: MaybeOnErrorReturn.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends T> f100651b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100652c;

        a(io.reactivex.v<? super T> vVar, qb.o<? super Throwable, ? extends T> oVar) {
            this.f100650a = vVar;
            this.f100651b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100652c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100652c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100650a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            try {
                T tApply = this.f100651b.apply(th);
                io.reactivex.internal.functions.b.g(tApply, "The valueSupplier returned a null value");
                this.f100650a.onSuccess(tApply);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f100650a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100652c, cVar)) {
                this.f100652c = cVar;
                this.f100650a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100650a.onSuccess(t10);
        }
    }

    public c1(io.reactivex.y<T> yVar, qb.o<? super Throwable, ? extends T> oVar) {
        super(yVar);
        this.f100649b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100649b));
    }
}