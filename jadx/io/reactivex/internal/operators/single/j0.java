package io.reactivex.internal.operators.single;

/* JADX INFO: compiled from: SingleLift.java */
/* JADX INFO: loaded from: classes7.dex */
public final class j0<T, R> extends io.reactivex.k0<R> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final io.reactivex.q0<T> f102867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.p0<? extends R, ? super T> f102868b;

    public j0(io.reactivex.q0<T> q0Var, io.reactivex.p0<? extends R, ? super T> p0Var) {
        this.f102867a = q0Var;
        this.f102868b = p0Var;
    }

    @Override // io.reactivex.k0
    protected void subscribeActual(io.reactivex.n0<? super R> n0Var) {
        try {
            io.reactivex.n0<? super Object> n0VarA = this.f102868b.a(n0Var);
            io.reactivex.internal.functions.b.g(n0VarA, "The onLift returned a null SingleObserver");
            this.f102867a.subscribe(n0VarA);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.l(th, n0Var);
        }
    }
}