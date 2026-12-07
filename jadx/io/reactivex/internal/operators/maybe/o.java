package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeDelayWithCompletable.java */
/* JADX INFO: loaded from: classes7.dex */
public final class o<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.y<T> f100843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.i f100844b;

    /* JADX INFO: compiled from: MaybeDelayWithCompletable.java */
    static final class a<T> implements io.reactivex.v<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f100845a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.v<? super T> f100846b;

        a(AtomicReference<io.reactivex.disposables.c> atomicReference, io.reactivex.v<? super T> vVar) {
            this.f100845a = atomicReference;
            this.f100846b = vVar;
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100846b.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100846b.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.c(this.f100845a, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100846b.onSuccess(t10);
        }
    }

    /* JADX INFO: compiled from: MaybeDelayWithCompletable.java */
    static final class b<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.f, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100847c = 703409937383992161L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100848a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.y<T> f100849b;

        b(io.reactivex.v<? super T> vVar, io.reactivex.y<T> yVar) {
            this.f100848a = vVar;
            this.f100849b = yVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.f
        public void onComplete() {
            this.f100849b.subscribe(new a(this, this.f100848a));
        }

        @Override // io.reactivex.f
        public void onError(Throwable th) {
            this.f100848a.onError(th);
        }

        @Override // io.reactivex.f
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100848a.onSubscribe(this);
            }
        }
    }

    public o(io.reactivex.y<T> yVar, io.reactivex.i iVar) {
        this.f100843a = yVar;
        this.f100844b = iVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100844b.subscribe(new b(vVar, this.f100843a));
    }
}