package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableLift.java */
/* JADX INFO: loaded from: classes7.dex */
public final class v1<R, T> extends a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.f0<? extends R, ? super T> f102348b;

    public v1(io.reactivex.g0<T> g0Var, io.reactivex.f0<? extends R, ? super T> f0Var) {
        super(g0Var);
        this.f102348b = f0Var;
    }

    @Override // io.reactivex.b0
    public void H5(io.reactivex.i0<? super R> i0Var) {
        try {
            io.reactivex.i0<? super Object> i0VarA = this.f102348b.a(i0Var);
            io.reactivex.internal.functions.b.g(i0VarA, "Operator " + this.f102348b + " returned a null Observer");
            this.f101221a.b(i0VarA);
        } catch (NullPointerException e10) {
            throw e10;
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.plugins.a.Y(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }
}