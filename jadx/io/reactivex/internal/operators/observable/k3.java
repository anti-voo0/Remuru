package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableSkipUntil.java */
/* JADX INFO: loaded from: classes7.dex */
public final class k3<T, U> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.g0<U> f101769b;

    /* JADX INFO: compiled from: ObservableSkipUntil.java */
    final class a implements io.reactivex.i0<U> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.internal.disposables.a f101770a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final b<T> f101771b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final io.reactivex.observers.m<T> f101772c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        io.reactivex.disposables.c f101773d;

        a(io.reactivex.internal.disposables.a aVar, b<T> bVar, io.reactivex.observers.m<T> mVar) {
            this.f101770a = aVar;
            this.f101771b = bVar;
            this.f101772c = mVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101771b.f101778d = true;
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101770a.dispose();
            this.f101772c.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(U u10) {
            this.f101773d.dispose();
            this.f101771b.f101778d = true;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101773d, cVar)) {
                this.f101773d = cVar;
                this.f101770a.b(1, cVar);
            }
        }
    }

    /* JADX INFO: compiled from: ObservableSkipUntil.java */
    static final class b<T> implements io.reactivex.i0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f101775a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final io.reactivex.internal.disposables.a f101776b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f101777c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        volatile boolean f101778d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f101779e;

        b(io.reactivex.i0<? super T> i0Var, io.reactivex.internal.disposables.a aVar) {
            this.f101775a = i0Var;
            this.f101776b = aVar;
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            this.f101776b.dispose();
            this.f101775a.onComplete();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f101776b.dispose();
            this.f101775a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            if (this.f101779e) {
                this.f101775a.onNext(t10);
            } else if (this.f101778d) {
                this.f101779e = true;
                this.f101775a.onNext(t10);
            }
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f101777c, cVar)) {
                this.f101777c = cVar;
                this.f101776b.b(0, cVar);
            }
        }
    }

    public k3(io.reactivex.g0<T> g0Var, io.reactivex.g0<U> g0Var2) {
        super(g0Var);
        this.f101769b = g0Var2;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        io.reactivex.observers.m mVar = new io.reactivex.observers.m(i0Var, false);
        io.reactivex.internal.disposables.a aVar = new io.reactivex.internal.disposables.a(2);
        mVar.onSubscribe(aVar);
        b bVar = new b(mVar, aVar);
        this.f101769b.b(new a(aVar, bVar, mVar));
        this.f101221a.b(bVar);
    }
}