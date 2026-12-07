package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleDoOnSubscribe.java */
/* JADX INFO: loaded from: classes7.dex */
public final class s<T> extends io.reactivex.k0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.g<? super io.reactivex.disposables.c> f102943b;

    /* JADX INFO: compiled from: SingleDoOnSubscribe.java */
    static final class a<T> implements io.reactivex.n0<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.n0<? super T> f102944a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.g<? super io.reactivex.disposables.c> f102945b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f102946c;

        a(io.reactivex.n0<? super T> n0Var, qb.g<? super io.reactivex.disposables.c> gVar) {
            this.f102944a = n0Var;
            this.f102945b = gVar;
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            if (this.f102946c) {
                io.reactivex.plugins.a.Y(th);
            } else {
                this.f102944a.onError(th);
            }
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            try {
                this.f102945b.accept(cVar);
                this.f102944a.onSubscribe(cVar);
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102946c = true;
                cVar.dispose();
                io.reactivex.internal.disposables.e.l(th, this.f102944a);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            if (this.f102946c) {
                return;
            }
            this.f102944a.onSuccess(t10);
        }
    }

    public s(io.reactivex.q0<T> q0Var, qb.g<? super io.reactivex.disposables.c> gVar) {
        this.f102942a = q0Var;
        this.f102943b = gVar;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super T> n0Var) {
        this.f102942a.subscribe(new a(n0Var, this.f102943b));
    }
}