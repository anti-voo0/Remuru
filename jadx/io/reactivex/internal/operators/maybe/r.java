package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MaybeDoFinally.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.a f100868b;

    /* JADX INFO: compiled from: MaybeDoFinally.java */
    static final class a<T> extends AtomicInteger implements io.reactivex.v<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f100869d = 4109457741734051389L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100870a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.a f100871b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f100872c;

        a(io.reactivex.v<? super T> vVar, qb.a aVar) {
            this.f100870a = vVar;
            this.f100871b = aVar;
        }

        void a() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f100871b.run();
                } catch (Throwable th) {
                    io.reactivex.exceptions.a.b(th);
                    io.reactivex.plugins.a.Y(th);
                }
            }
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f100872c.dispose();
            a();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f100872c.isDisposed();
        }

        @Override // io.reactivex.v
        public void onComplete() {
            this.f100870a.onComplete();
            a();
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100870a.onError(th);
            a();
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f100872c, cVar)) {
                this.f100872c = cVar;
                this.f100870a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100870a.onSuccess(t10);
            a();
        }
    }

    public r(io.reactivex.y<T> yVar, qb.a aVar) {
        super(yVar);
        this.f100868b = aVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100868b));
    }
}