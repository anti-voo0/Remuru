package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleContains.java */
/* JADX INFO: loaded from: classes7.dex */
public final class c<T> extends io.reactivex.k0<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Object f102803b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final qb.d<Object, Object> f102804c;

    /* JADX INFO: compiled from: SingleContains.java */
    final class a implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final io.reactivex.n0<? super Boolean> f102805a;

        a(io.reactivex.n0<? super Boolean> n0Var) {
            this.f102805a = n0Var;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102805a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            this.f102805a.onSubscribe(cVar);
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                c cVar = c.this;
                this.f102805a.onSuccess(Boolean.valueOf(cVar.f102804c.a(t10, cVar.f102803b)));
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102805a.onError(th);
            }
        }
    }

    public c(io.reactivex.q0<T> q0Var, Object obj, qb.d<Object, Object> dVar) {
        this.f102802a = q0Var;
        this.f102803b = obj;
        this.f102804c = dVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super Boolean> n0Var) {
        this.f102802a.subscribe(new a(n0Var));
    }
}