package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleDematerialize.java */
/* JADX INFO: loaded from: classes7.dex */
@pb.e
public final class k<T, R> extends io.reactivex.s<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.k0<T> f102869a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final qb.o<? super T, io.reactivex.a0<R>> f102870b;

    /* JADX INFO: compiled from: SingleDematerialize.java */
    static final class a<T, R> implements io.reactivex.n0<T>, io.reactivex.disposables.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final io.reactivex.v<? super R> f102871a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final qb.o<? super T, io.reactivex.a0<R>> f102872b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        io.reactivex.disposables.c f102873c;

        a(io.reactivex.v<? super R> vVar, qb.o<? super T, io.reactivex.a0<R>> oVar) {
            this.f102871a = vVar;
            this.f102872b = oVar;
        }

        @Override // io.reactivex.disposables.c
        public void dispose() {
            this.f102873c.dispose();
        }

        @Override // io.reactivex.disposables.c
        public boolean isDisposed() {
            return this.f102873c.isDisposed();
        }

        @Override // io.reactivex.n0
        public void onError(Throwable th) {
            this.f102871a.onError(th);
        }

        @Override // io.reactivex.n0
        public void onSubscribe(io.reactivex.disposables.c cVar) {
            if (io.reactivex.internal.disposables.d.h(this.f102873c, cVar)) {
                this.f102873c = cVar;
                this.f102871a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.n0
        public void onSuccess(T t10) {
            try {
                io.reactivex.a0<R> a0VarApply = this.f102872b.apply(t10);
                io.reactivex.internal.functions.b.g(a0VarApply, "The selector returned a null Notification");
                io.reactivex.a0<R> a0Var = a0VarApply;
                if (a0Var.h()) {
                    this.f102871a.onSuccess((Object) a0Var.e());
                } else if (a0Var.f()) {
                    this.f102871a.onComplete();
                } else {
                    this.f102871a.onError(a0Var.d());
                }
            } catch (Throwable th) {
                io.reactivex.exceptions.a.b(th);
                this.f102871a.onError(th);
            }
        }
    }

    public k(io.reactivex.k0<T> k0Var, qb.o<? super T, io.reactivex.a0<R>> oVar) {
        this.f102869a = k0Var;
        this.f102870b = oVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        this.f102869a.subscribe(new a(vVar, this.f102870b));
    }
}