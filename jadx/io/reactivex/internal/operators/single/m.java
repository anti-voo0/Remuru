package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleDoAfterSuccess.java */
/* JADX INFO: loaded from: classes7.dex */
public final class m<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102882a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super T> f102883b;

    /* JADX INFO: compiled from: SingleDoAfterSuccess.java */
    static final class a<T> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102884a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super T> f102885b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102886c;

        a(io.reactivex.n0<? super T> n0Var, qb.g<? super T> gVar) {
            this.f102884a = n0Var;
            this.f102885b = gVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102886c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102886c.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102884a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102886c, cVar)) {
                this.f102886c = cVar;
                this.f102884a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            this.f102884a.onSuccess(t10);
            try {
                this.f102885b.accept(t10);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                io.reactivex.plugins.a.Y(th);
            }
        }
    }

    public m(io.reactivex.q0<T> q0Var, qb.g<? super T> gVar) {
        this.f102882a = q0Var;
        this.f102883b = gVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102882a.subscribe(new a(n0Var, this.f102883b));
    }
}