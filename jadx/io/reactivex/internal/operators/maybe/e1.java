package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeSubscribeOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e1<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f100693b;

    /* JADX INFO: compiled from: MaybeSubscribeOn.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final long f100694c = 8571289934935992137L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.internal.disposables.h f100695a = new io.reactivex.internal.disposables.h();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.v<? super T> f100696b;

        a(io.reactivex.v<? super T> vVar) {
            this.f100696b = vVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this);
            io.reactivex.internal.disposables.h hVar = this.f100695a;
            hVar.getClass();
            io.reactivex.internal.disposables.d.a(hVar);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(get());
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100696b.onComplete();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100696b.onError(th);
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this, cVar);
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100696b.onSuccess(t10);
        }
    }

    /* JADX INFO: compiled from: MaybeSubscribeOn.java */
    static final class b<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100697a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.y<T> f100698b;

        b(io.reactivex.v<? super T> vVar, io.reactivex.y<T> yVar) {
            this.f100697a = vVar;
            this.f100698b = yVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f100698b.subscribe(this.f100697a);
        }
    }

    public e1(io.reactivex.y<T> yVar, io.reactivex.j0 j0Var) {
        super(yVar);
        this.f100693b = j0Var;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        a aVar = new a(vVar);
        vVar.onSubscribe(aVar);
        io.reactivex.internal.disposables.h hVar = aVar.f100695a;
        io.reactivex.disposables.c cVarF = this.f100693b.f(new b(aVar, this.f100599a));
        hVar.getClass();
        io.reactivex.internal.disposables.d.c(hVar, cVarF);
    }
}