package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableSkipWhile.java */
/* JADX INFO: loaded from: classes7.dex */
public final class l3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f101820b;

    /* JADX INFO: compiled from: ObservableSkipWhile.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101821a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f101822b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101823c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101824d;

        a(io.reactivex.i0<? super T> i0Var, qb.r<? super T> rVar) {
            this.f101821a = i0Var;
            this.f101822b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101823c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101823c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101821a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101821a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101824d) {
                this.f101821a.onNext(t10);
                return;
            }
            try {
                if (this.f101822b.test(t10)) {
                    return;
                }
                this.f101824d = true;
                this.f101821a.onNext(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101823c.dispose();
                this.f101821a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101823c, cVar)) {
                this.f101823c = cVar;
                this.f101821a.onSubscribe(this);
            }
        }
    }

    public l3(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        super(g0Var);
        this.f101820b = rVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101820b));
    }
}