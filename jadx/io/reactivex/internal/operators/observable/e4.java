package io.reactivex.internal.operators.observable;

import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: ObservableUnsubscribeOn.java */
/* JADX INFO: loaded from: classes7.dex */
public final class e4<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f101463b;

    /* JADX INFO: compiled from: ObservableUnsubscribeOn.java */
    static final class a<T> extends AtomicBoolean implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final long f101464d = 1015244841293359600L;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.j0 f101466b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101467c;

        /* JADX INFO: renamed from: io.reactivex.internal.operators.observable.e4$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ObservableUnsubscribeOn.java */
        final class RunnableC1114a implements Runnable {
            RunnableC1114a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.f101467c.dispose();
            }
        }

        a(io.reactivex.i0<? super T> i0Var, io.reactivex.j0 j0Var) {
            this.f101465a = i0Var;
            this.f101466b = j0Var;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            if (compareAndSet(false, true)) {
                this.f101466b.f(new RunnableC1114a());
            }
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return get();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (get()) {
                return;
            }
            this.f101465a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (get()) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101465a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (get()) {
                return;
            }
            this.f101465a.onNext(t10);
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101467c, cVar)) {
                this.f101467c = cVar;
                this.f101465a.onSubscribe(this);
            }
        }
    }

    public e4(io.reactivex.g0<T> g0Var, io.reactivex.j0 j0Var) {
        super(g0Var);
        this.f101463b = j0Var;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101463b));
    }
}