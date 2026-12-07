package io.reactivex.internal.operators.observable;

/* JADX INFO: compiled from: ObservableDoOnLifecycle.java */
/* JADX INFO: loaded from: classes7.dex */
public final class p0<T> extends a<T, T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final qb.g<? super io.reactivex.disposables.c> f102020b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final qb.a f102021c;

    public p0(io.reactivex.b0<T> b0Var, qb.g<? super io.reactivex.disposables.c> gVar, qb.a aVar) {
        super(b0Var);
        this.f102020b = gVar;
        this.f102021c = aVar;
    }

    @Override // io.reactivex.b0
    protected void H5(io.reactivex.i0<? super T> i0Var) {
        this.f101221a.b(new io.reactivex.internal.observers.n(i0Var, this.f102020b, this.f102021c));
    }
}