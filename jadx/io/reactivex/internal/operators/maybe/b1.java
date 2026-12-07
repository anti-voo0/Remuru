package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeOnErrorNext.java */
/* JADX INFO: loaded from: classes7.dex */
public final class b1<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super Throwable, ? extends io.reactivex.y<? extends T>> f100623b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final boolean f100624c;

    /* JADX INFO: compiled from: MaybeOnErrorNext.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100625d = 2026620218879969836L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100626a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super Throwable, ? extends io.reactivex.y<? extends T>> f100627b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f100628c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.maybe.b1$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MaybeOnErrorNext.java */
        static final class C1089a<T> implements io.reactivex.v<T> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final io.reactivex.v<? super T> f100629a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final AtomicReference<io.reactivex.disposables.c> f100630b;

            C1089a(io.reactivex.v<? super T> vVar, AtomicReference<io.reactivex.disposables.c> atomicReference) {
                this.f100629a = vVar;
                this.f100630b = atomicReference;
            }

            @Override // io.reactivex.v
            public void onComplete() {
                this.f100629a.onComplete();
            }

            @Override // io.reactivex.v
            public void onError(Throwable th) {
                this.f100629a.onError(th);
            }

            @Override // io.reactivex.v
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this.f100630b, cVar);
            }

            @Override // io.reactivex.v
            public void onSuccess(T t10) {
                this.f100629a.onSuccess(t10);
            }
        }

        a(io.reactivex.v<? super T> vVar, qb.o<? super Throwable, ? extends io.reactivex.y<? extends T>> oVar, boolean z10) {
            this.f100626a = vVar;
            this.f100627b = oVar;
            this.f100628c = z10;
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
            this.f100626a.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            if (!this.f100628c && !(th instanceof Exception)) {
                this.f100626a.onError(th);
                return;
            }
            try {
                io.reactivex.y<? extends T> yVarApply = this.f100627b.apply(th);
                io.reactivex.internal.functions.b.g(yVarApply, "The resumeFunction returned a null MaybeSource");
                io.reactivex.y<? extends T> yVar = yVarApply;
                io.reactivex.internal.disposables.d.c(this, null);
                yVar.subscribe(new C1089a(this.f100626a, this));
            } catch (Throwable th2) {
                io.reactivex.exceptions.a.b(th2);
                this.f100626a.onError(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100626a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100626a.onSuccess(t10);
        }
    }

    public b1(io.reactivex.y<T> yVar, qb.o<? super Throwable, ? extends io.reactivex.y<? extends T>> oVar, boolean z10) {
        super(yVar);
        this.f100623b = oVar;
        this.f100624c = z10;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100623b, this.f100624c));
    }
}