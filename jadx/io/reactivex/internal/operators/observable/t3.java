package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: ObservableTakeUntil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class t3<T, U> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<? extends U> f102266b;

    /* JADX INFO: compiled from: ObservableTakeUntil.java */
    static final class a<T, U> extends AtomicInteger implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final long f102267e = 1418547743690811973L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102268a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReference<io.reactivex.disposables.c> f102269b = new AtomicReference<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final a<T, U>.C1120a f102270c = new C1120a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final io.reactivex.internal.util.c f102271d = new io.reactivex.internal.util.c();

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.t3$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableTakeUntil.java */
        final class C1120a extends AtomicReference<io.reactivex.disposables.c> implements io.reactivex.i0<U> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private static final long f102272b = -8693423678067375039L;

            C1120a() {
            }

            @Override // io.reactivex.i0
            public void onComplete() {
                a.this.a();
            }

            @Override // io.reactivex.i0
            public void onError(Throwable th) {
                a.this.b(th);
            }

            @Override // io.reactivex.i0
            public void onNext(U u10) {
                io.reactivex.internal.disposables.d.a(this);
                a.this.a();
            }

            @Override // io.reactivex.i0
            public void onSubscribe(io.reactivex.disposables.c cVar) {
                io.reactivex.internal.disposables.d.f(this, cVar);
            }
        }

        a(io.reactivex.i0<? super T> i0Var) {
            this.f102268a = i0Var;
        }

        void a() {
            io.reactivex.internal.disposables.d.a(this.f102269b);
            io.reactivex.internal.util.l.a(this.f102268a, this, this.f102271d);
        }

        void b(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102269b);
            io.reactivex.internal.util.l.c(this.f102268a, th, this, this.f102271d);
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            io.reactivex.internal.disposables.d.a(this.f102269b);
            io.reactivex.internal.disposables.d.a(this.f102270c);
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return io.reactivex.internal.disposables.d.b(this.f102269b.get());
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            io.reactivex.internal.disposables.d.a(this.f102270c);
            io.reactivex.internal.util.l.a(this.f102268a, this, this.f102271d);
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            io.reactivex.internal.disposables.d.a(this.f102270c);
            io.reactivex.internal.util.l.c(this.f102268a, th, this, this.f102271d);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            io.reactivex.internal.util.l.e(this.f102268a, t10, this, this.f102271d);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            io.reactivex.internal.disposables.d.f(this.f102269b, cVar);
        }
    }

    public t3(io.reactivex.g0<T> g0Var, io.reactivex.g0<? extends U> g0Var2) {
        super(g0Var);
        this.f102266b = g0Var2;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        a aVar = new a(i0Var);
        i0Var.onSubscribe(aVar);
        this.f102266b.b(aVar.f102270c);
        this.f101221a.b(aVar);
    }
}