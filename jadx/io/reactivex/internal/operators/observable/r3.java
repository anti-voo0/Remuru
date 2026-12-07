package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableTakeLastOne.java */
/* JADX INFO: loaded from: classes7.dex */
public final class r3<T> extends io.reactivex.internal.operators.observable.a<T, T> {

    /* JADX INFO: compiled from: ObservableTakeLastOne.java */
    static final class a<T> implements io.reactivex.i0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.i0<? super T> f102161a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        io.reactivex.disposables.c f102162b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        T f102163c;

        a(io.reactivex.i0<? super T> i0Var) {
            this.f102161a = i0Var;
        }

        void a() {
            T t10 = this.f102163c;
            if (t10 != null) {
                this.f102163c = null;
                this.f102161a.onNext(t10);
            }
            this.f102161a.onComplete();
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102163c = null;
            this.f102162b.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102162b.isDisposed();
        }

        @Override // io.reactivex.i0
        public void onComplete() {
            a();
        }

        @Override // io.reactivex.i0
        public void onError(Throwable th) {
            this.f102163c = null;
            this.f102161a.onError(th);
        }

        @Override // io.reactivex.i0
        public void onNext(T t10) {
            this.f102163c = t10;
        }

        @Override // io.reactivex.i0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102162b, cVar)) {
                this.f102162b = cVar;
                this.f102161a.onSubscribe(this);
            }
        }
    }

    public r3(io.reactivex.g0<T> g0Var) {
        super(g0Var);
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new a(i0Var));
    }
}