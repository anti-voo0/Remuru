package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableAll.java */
/* JADX INFO: loaded from: classes7.dex */
public final class f<T> extends io.reactivex.internal.operators.observable.a<T, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f101469b;

    /* JADX INFO: compiled from: ObservableAll.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Boolean> f101470a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f101471b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101472c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101473d;

        a(io.reactivex.i0<? super Boolean> i0Var, qb.r<? super T> rVar) {
            this.f101470a = i0Var;
            this.f101471b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101472c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101472c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101473d) {
                return;
            }
            this.f101473d = true;
            this.f101470a.onNext(Boolean.TRUE);
            this.f101470a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101473d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101473d = true;
                this.f101470a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101473d) {
                return;
            }
            try {
                if (this.f101471b.test(t10)) {
                    return;
                }
                this.f101473d = true;
                this.f101472c.dispose();
                this.f101470a.onNext(Boolean.FALSE);
                this.f101470a.onComplete();
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101472c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101472c, cVar)) {
                this.f101472c = cVar;
                this.f101470a.onSubscribe(this);
            }
        }
    }

    public f(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        super(g0Var);
        this.f101469b = rVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super Boolean> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101469b));
    }
}