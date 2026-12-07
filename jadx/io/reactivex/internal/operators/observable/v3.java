package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableTakeWhile.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f102357b;

    /* JADX INFO: compiled from: ObservableTakeWhile.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f102359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102360c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f102361d;

        a(io.reactivex.i0<? super T> i0Var, qb.r<? super T> rVar) {
            this.f102358a = i0Var;
            this.f102359b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102360c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102360c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102361d) {
                return;
            }
            this.f102361d = true;
            this.f102358a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102361d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102361d = true;
                this.f102358a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102361d) {
                return;
            }
            try {
                if (this.f102359b.test(t10)) {
                    this.f102358a.onNext(t10);
                    return;
                }
                this.f102361d = true;
                this.f102360c.dispose();
                this.f102358a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102360c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102360c, cVar)) {
                this.f102360c = cVar;
                this.f102358a.onSubscribe(this);
            }
        }
    }

    public v3(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        super(g0Var);
        this.f102357b = rVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102357b));
    }
}