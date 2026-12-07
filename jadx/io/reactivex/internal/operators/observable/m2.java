package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableReduceMaybe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m2<T> extends io.reactivex.s<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.g0<T> f101855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.c<T, T, T> f101856b;

    /* JADX INFO: compiled from: ObservableReduceMaybe.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super T> f101857a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.c<T, T, T> f101858b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101859c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        T f101860d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        io.reactivex.disposables.c f101861e;

        a(io.reactivex.v<? super T> vVar, qb.c<T, T, T> cVar) {
            this.f101857a = vVar;
            this.f101858b = cVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101861e.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101861e.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101859c) {
                return;
            }
            this.f101859c = true;
            T t10 = this.f101860d;
            this.f101860d = null;
            if (t10 != null) {
                this.f101857a.onSuccess(t10);
            } else {
                this.f101857a.onComplete();
            }
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101859c) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f101859c = true;
            this.f101860d = null;
            this.f101857a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101859c) {
                return;
            }
            T t11 = this.f101860d;
            if (t11 == null) {
                this.f101860d = t10;
                return;
            }
            try {
                T tApply = this.f101858b.apply(t11, t10);
                io.reactivex.internal.functions.b.g(tApply, "The reducer returned a null value");
                this.f101860d = tApply;
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101861e.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101861e, cVar)) {
                this.f101861e = cVar;
                this.f101857a.onSubscribe(this);
            }
        }
    }

    public m2(io.reactivex.g0<T> g0Var, qb.c<T, T, T> cVar) {
        this.f101855a = g0Var;
        this.f101856b = cVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super T> vVar) {
        this.f101855a.b(new a(vVar, this.f101856b));
    }
}