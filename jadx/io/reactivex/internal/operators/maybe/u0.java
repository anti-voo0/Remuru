package io.reactivex.internal.operators.maybe;

/* JADX INFO: compiled from: MaybeLift.java */
/* JADX INFO: loaded from: classes7.dex */
public final class u0<T, R> extends a<T, R> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final io.reactivex.x<? extends R, ? super T> f100913b;

    public u0(io.reactivex.y<T> yVar, io.reactivex.x<? extends R, ? super T> xVar) {
        super(yVar);
        this.f100913b = xVar;
    }

    @Override // io.reactivex.s
    protected void subscribeActual(io.reactivex.v<? super R> vVar) {
        try {
            io.reactivex.v<? super Object> vVarA = this.f100913b.a(vVar);
            io.reactivex.internal.functions.b.g(vVarA, "The operator returned a null MaybeObserver");
            this.f100599a.subscribe(vVarA);
        } catch (Throwable th) {
            io.reactivex.exceptions.a.b(th);
            io.reactivex.internal.disposables.e.h(th, vVar);
        }
    }
}