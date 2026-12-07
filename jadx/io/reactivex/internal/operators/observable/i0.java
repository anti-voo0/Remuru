package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDematerialize.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i0<T, R> extends io.reactivex.internal.operators.observable.a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, ? extends io.reactivex.a0<R>> f101620b;

    /* JADX INFO: compiled from: ObservableDematerialize.java */
    static final class a<T, R> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super R> f101621a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, ? extends io.reactivex.a0<R>> f101622b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f101623c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f101624d;

        a(io.reactivex.i0<? super R> i0Var, qb.o<? super T, ? extends io.reactivex.a0<R>> oVar) {
            this.f101621a = i0Var;
            this.f101622b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101624d.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101624d.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101623c) {
                return;
            }
            this.f101623c = true;
            this.f101621a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101623c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101623c = true;
                this.f101621a.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101623c) {
                if (t10 instanceof io.reactivex.a0) {
                    io.reactivex.a0 a0Var = (io.reactivex.a0) t10;
                    if (a0Var.g()) {
                        io.reactivex.plugins.a.Y(a0Var.d());
                        return;
                    }
                    return;
                }
                return;
            }
            try {
                io.reactivex.a0<R> a0VarApply = this.f101622b.apply(t10);
                io.reactivex.internal.functions.b.g(a0VarApply, "The selector returned a null Notification");
                io.reactivex.a0<R> a0Var2 = a0VarApply;
                if (a0Var2.g()) {
                    this.f101624d.dispose();
                    onError(a0Var2.d());
                } else if (!a0Var2.f()) {
                    this.f101621a.onNext((Object) a0Var2.e());
                } else {
                    this.f101624d.dispose();
                    onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101624d.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101624d, cVar)) {
                this.f101624d = cVar;
                this.f101621a.onSubscribe(this);
            }
        }
    }

    public i0(io.reactivex.g0<T> g0Var, qb.o<? super T, ? extends io.reactivex.a0<R>> oVar) {
        super(g0Var);
        this.f101620b = oVar;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101620b));
    }
}