package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;

/* JADX INFO: compiled from: MaybeOnErrorComplete.java */
/* JADX INFO: loaded from: classes7.dex */
public final class a1<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super Throwable> f100608b;

    /* JADX INFO: compiled from: MaybeOnErrorComplete.java */
    static final class a<T> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100609a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super Throwable> f100610b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100611c;

        a(io.reactivex.v<? super T> vVar, qb.r<? super Throwable> rVar) {
            this.f100609a = vVar;
            this.f100610b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100611c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100611c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100609a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            try {
                if (this.f100610b.test(th)) {
                    this.f100609a.onComplete();
                } else {
                    this.f100609a.onError(th);
                }
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f100609a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100611c, cVar)) {
                this.f100611c = cVar;
                this.f100609a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100609a.onSuccess(t10);
        }
    }

    public a1(io.reactivex.y<T> yVar, qb.r<? super Throwable> rVar) {
        super(yVar);
        this.f100608b = rVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100608b));
    }
}