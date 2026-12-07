package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: MaybeDoOnTerminate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f100897b;

    /* JADX INFO: compiled from: MaybeDoOnTerminate.java */
    final class a implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100898a;

        a(io.reactivex.v<? super T> vVar) {
            this.f100898a = vVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            try {
                t.this.f100897b.run();
                this.f100898a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100898a.onError(th);
            }
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            try {
                t.this.f100897b.run();
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                th = new CompositeException(th, th2);
            }
            this.f100898a.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f100898a.onSubscribe(cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            try {
                t.this.f100897b.run();
                this.f100898a.onSuccess(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f100898a.onError(th);
            }
        }
    }

    public t(io.reactivex.y<T> yVar, qb.a aVar) {
        this.f100896a = yVar;
        this.f100897b = aVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100896a.subscribe(new a(vVar));
    }
}