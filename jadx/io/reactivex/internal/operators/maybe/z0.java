package io.reactivex.internal.operators.maybe;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MaybeObserveOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class z0<T> extends io.reactivex.internal.operators.maybe.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f100961b;

    /* JADX INFO: compiled from: MaybeObserveOn.java */
    static final class a<T> extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.v<T>, io.reactivex.disposables.c, Runnable {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f100962e = 8571289934935992137L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f100963a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f100964b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f100965c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Throwable f100966d;

        a(io.reactivex.v<? super T> vVar, io.reactivex.j0 j0Var) {
            this.f100963a = vVar;
            this.f100964b = j0Var;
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
            io.reactivex.internal.disposables.d.c(this, this.f100964b.f(this));
        }

        @Override // io.reactivex.v
        public void onError(Throwable th) {
            this.f100966d = th;
            io.reactivex.internal.disposables.d.c(this, this.f100964b.f(this));
        }

        @Override // io.reactivex.v
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.f(this, cVar)) {
                this.f100963a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.v
        public void onSuccess(T t10) {
            this.f100965c = t10;
            io.reactivex.internal.disposables.d.c(this, this.f100964b.f(this));
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable th = this.f100966d;
            if (th != null) {
                this.f100966d = null;
                this.f100963a.onError(th);
                return;
            }
            T t10 = this.f100965c;
            if (t10 == null) {
                this.f100963a.onComplete();
            } else {
                this.f100965c = null;
                this.f100963a.onSuccess(t10);
            }
        }
    }

    public z0(io.reactivex.y<T> yVar, io.reactivex.j0 j0Var) {
        super(yVar);
        this.f100961b = j0Var;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f100599a.subscribe(new a(vVar, this.f100961b));
    }
}