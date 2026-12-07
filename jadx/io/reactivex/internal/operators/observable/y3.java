package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ObservableTimeInterval.java */
/* JADX INFO: loaded from: classes7.dex */
public final class y3<T> extends io.reactivex.internal.operators.observable.a<T, io.reactivex.schedulers.d<T>> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.j0 f102523b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final TimeUnit f102524c;

    /* JADX INFO: compiled from: ObservableTimeInterval.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super io.reactivex.schedulers.d<T>> f102525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final TimeUnit f102526b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.j0 f102527c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f102528d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f102529e;

        a(io.reactivex.i0<? super io.reactivex.schedulers.d<T>> i0Var, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
            this.f102525a = i0Var;
            this.f102527c = j0Var;
            this.f102526b = timeUnit;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102529e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102529e.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f102525a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102525a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long jE = this.f102527c.e(this.f102526b);
            long j10 = this.f102528d;
            this.f102528d = jE;
            this.f102525a.onNext(new io.reactivex.schedulers.d(t10, jE - j10, this.f102526b));
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102529e, cVar)) {
                this.f102529e = cVar;
                this.f102528d = this.f102527c.e(this.f102526b);
                this.f102525a.onSubscribe(this);
            }
        }
    }

    public y3(io.reactivex.g0<T> g0Var, TimeUnit timeUnit, io.reactivex.j0 j0Var) {
        super(g0Var);
        this.f102523b = j0Var;
        this.f102524c = timeUnit;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super io.reactivex.schedulers.d<T>> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102524c, this.f102523b));
    }
}