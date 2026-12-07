package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableSkip.java */
/* JADX INFO: loaded from: classes7.dex */
public final class h3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f101595b;

    /* JADX INFO: compiled from: ObservableSkip.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101596a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        long f101597b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101598c;

        a(io.reactivex.i0<? super T> i0Var, long j10) {
            this.f101596a = i0Var;
            this.f101597b = j10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101598c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101598c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101596a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101596a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            long j10 = this.f101597b;
            if (j10 != 0) {
                this.f101597b = j10 - 1;
            } else {
                this.f101596a.onNext(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101598c, cVar)) {
                this.f101598c = cVar;
                this.f101596a.onSubscribe(this);
            }
        }
    }

    public h3(io.reactivex.g0<T> g0Var, long j10) {
        super(g0Var);
        this.f101595b = j10;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101595b));
    }
}