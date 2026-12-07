package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: MaybeDoOnEvent.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.b<? super T, ? super Throwable> f100880b;

    /* JADX INFO: compiled from: MaybeDoOnEvent.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100881a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.b<? super T, ? super Throwable> f100882b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100883c;

        a(io.reactivex.v<? super T> vVar, qb.b<? super T, ? super Throwable> bVar) {
            this.f100881a = vVar;
            this.f100882b = bVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100883c.dispose();
            this.f100883c = io.reactivex.internal.disposables.d.DISPOSED;
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100883c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100883c = io.reactivex.internal.disposables.d.DISPOSED;
            try {
                this.f100882b.accept(null, null);
                this.f100881a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100881a.onError(th);
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100883c = io.reactivex.internal.disposables.d.DISPOSED;
            try {
                this.f100882b.accept(null, th);
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f100881a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100883c, cVar)) {
                this.f100883c = cVar;
                this.f100881a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100883c = io.reactivex.internal.disposables.d.DISPOSED;
            try {
                this.f100882b.accept(t10, null);
                this.f100881a.onSuccess(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100881a.onError(th);
            }
        }
    }

    public s(io.reactivex.y<T> yVar, qb.b<? super T, ? super Throwable> bVar) {
        super(yVar);
        this.f100880b = bVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100880b));
    }
}