package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableTake.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long f102046b;

    /* JADX INFO: compiled from: ObservableTake.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f102048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102049c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        long f102050d;

        a(io.reactivex.i0<? super T> i0Var, long j10) {
            this.f102047a = i0Var;
            this.f102050d = j10;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102049c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102049c.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            if (this.f102048b) {
                return;
            }
            this.f102048b = true;
            this.f102049c.dispose();
            this.f102047a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            if (this.f102048b) {
                io.reactivex.plugins.a.Y(th);
                return;
            }
            this.f102048b = true;
            this.f102049c.dispose();
            this.f102047a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f102048b) {
                return;
            }
            long j10 = this.f102050d;
            long j11 = j10 - 1;
            this.f102050d = j11;
            if (j10 > 0) {
                boolean z10 = j11 == 0;
                this.f102047a.onNext(t10);
                if (z10) {
                    onComplete();
                }
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102049c, cVar)) {
                this.f102049c = cVar;
                if (this.f102050d != 0) {
                    this.f102047a.onSubscribe(this);
                    return;
                }
                this.f102048b = true;
                cVar.dispose();
                io.reactivex.internal.disposables.e.d(this.f102047a);
            }
        }
    }

    public p3(io.reactivex.g0<T> g0Var, long j10) {
        super(g0Var);
        this.f102046b = j10;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var, this.f102046b));
    }
}