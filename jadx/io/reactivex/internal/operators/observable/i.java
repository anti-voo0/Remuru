package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableAny.java */
/* JADX INFO: loaded from: classes7.dex */
public final class i<T> extends io.reactivex.internal.operators.observable.a<T, Boolean> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.r<? super T> f101615b;

    /* JADX INFO: compiled from: ObservableAny.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super Boolean> f101616a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.r<? super T> f101617b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101618c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f101619d;

        a(io.reactivex.i0<? super Boolean> i0Var, qb.r<? super T> rVar) {
            this.f101616a = i0Var;
            this.f101617b = rVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f101618c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f101618c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f101619d) {
                return;
            }
            this.f101619d = true;
            this.f101616a.onNext(Boolean.FALSE);
            this.f101616a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f101619d) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f101619d = true;
                this.f101616a.onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101619d) {
                return;
            }
            try {
                if (this.f101617b.test(t10)) {
                    this.f101619d = true;
                    this.f101618c.dispose();
                    this.f101616a.onNext(Boolean.TRUE);
                    this.f101616a.onComplete();
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f101618c.dispose();
                onError(th);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101618c, cVar)) {
                this.f101618c = cVar;
                this.f101616a.onSubscribe(this);
            }
        }
    }

    public i(io.reactivex.g0<T> g0Var, qb.r<? super T> rVar) {
        super(g0Var);
        this.f101615b = rVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super Boolean> i0Var) {
        this.f101221a.b(new a(i0Var, this.f101615b));
    }
}