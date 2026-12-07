package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableTakeUntilPredicate.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f102308b;

    /* JADX INFO: compiled from: ObservableTakeUntilPredicate.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102309a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f102310b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102311c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102312d;

        a(io.reactivex.i0<? super T> i0Var, qb.r<? super T> rVar) {
            this.f102309a = i0Var;
            this.f102310b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102311c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102311c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102312d) {
                return;
            }
            this.f102312d = true;
            this.f102309a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102312d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102312d = true;
                this.f102309a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102312d) {
                return;
            }
            this.f102309a.onNext(t10);
            try {
                if (this.f102310b.test(t10)) {
                    this.f102312d = true;
                    this.f102311c.dispose();
                    this.f102309a.onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102311c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102311c, cVar)) {
                this.f102311c = cVar;
                this.f102309a.onSubscribe(this);
            }
        }
    }

    public u3(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        super(g0Var);
        this.f102308b = rVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102308b));
    }
}