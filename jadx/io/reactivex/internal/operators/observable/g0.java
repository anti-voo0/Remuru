package io.reactivex.internal.operators.observable;

import io.reactivex.j0;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableDelay.java */
/* JADX INFO: loaded from: classes7.dex */
public final class g0<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101507b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f101508c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final io.reactivex.j0 f101509d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final boolean f101510e;

    /* JADX INFO: compiled from: ObservableDelay.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101511a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f101512b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final TimeUnit f101513c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final j0.c f101514d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f101515e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        io.reactivex.disposables.c f101516f;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableDelay.java */
        final class RunnableC1115a implements Runnable {
            RunnableC1115a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f101511a.onComplete();
                } finally {
                    a.this.f101514d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        final class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Throwable f101518a;

            b(Throwable th) {
                this.f101518a = th;
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    a.this.f101511a.onError(this.f101518a);
                } finally {
                    a.this.f101514d.dispose();
                }
            }
        }

        /* JADX INFO: compiled from: ObservableDelay.java */
        final class c implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final T f101520a;

            c(T t10) {
                this.f101520a = t10;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f101511a.onNext(this.f101520a);
            }
        }

        a(io.reactivex.i0<? super T> i0Var, long j10, TimeUnit timeUnit, j0.c cVar, boolean z10) {
            this.f101511a = i0Var;
            this.f101512b = j10;
            this.f101513c = timeUnit;
            this.f101514d = cVar;
            this.f101515e = z10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101516f.dispose();
            this.f101514d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101514d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101514d.c(new RunnableC1115a(), this.f101512b, this.f101513c);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101514d.c(new b(th), this.f101515e ? this.f101512b : 0L, this.f101513c);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f101514d.c(new c(t10), this.f101512b, this.f101513c);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101516f, cVar)) {
                this.f101516f = cVar;
                this.f101511a.onSubscribe(this);
            }
        }
    }

    public g0(io.reactivex.g0<T> g0Var, long j10, TimeUnit timeUnit, io.reactivex.j0 j0Var, boolean z10) {
        super(g0Var);
        this.f101507b = j10;
        this.f101508c = timeUnit;
        this.f101509d = j0Var;
        this.f101510e = z10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(this.f101510e ? i0Var : new io.reactivex.observers.m(i0Var, false), this.f101507b, this.f101508c, this.f101509d.d(), this.f101510e));
    }
}